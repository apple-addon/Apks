package p095E7;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p881t8.EnumC23303d;

/* JADX INFO: renamed from: E7.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1022s {

    /* JADX INFO: renamed from: a */
    public static final C1022s f3256a = new C1022s();

    /* JADX INFO: renamed from: E7.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3257a;

        static {
            int[] iArr = new int[EnumC23303d.values().length];
            try {
                iArr[EnumC23303d.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23303d.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23303d.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC23303d.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC23303d.IDLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC23303d.REQUEST_RECEIVED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f3257a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1737a(MediaEntity mediaEntity, EnumC23303d state) {
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        C19981l.m26525g(state, "state");
        if (mediaEntity == null || (relationships = mediaEntity.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        state.toString();
        for (MediaEntity track : entities) {
            f3256a.getClass();
            C19981l.m26525g(track, "track");
            LibraryAttributes libraryAttributes = track.getLibraryAttributes();
            if (libraryAttributes == null) {
                boolean zIsAvailable = track.isAvailable();
                Long persistentId = track.getPersistentId();
                ItemLibraryAttributes itemLibraryAttributes = new ItemLibraryAttributes(persistentId != null ? persistentId.longValue() : 0L);
                itemLibraryAttributes.setAvailable(zIsAvailable);
                libraryAttributes = itemLibraryAttributes;
            }
            track.setLibraryAttributes(libraryAttributes);
            m1739c(track, state, true);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m1738b(MediaEntity mediaEntity, EnumC23303d newState) {
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        LibraryAttributes libraryAttributes3;
        LibraryAttributes libraryAttributes4;
        LibraryAttributes libraryAttributes5;
        LibraryAttributes libraryAttributes6;
        C19981l.m26525g(newState, "newState");
        if (mediaEntity != null && (libraryAttributes6 = mediaEntity.getLibraryAttributes()) != null) {
            libraryAttributes6.getActionButtonState();
        }
        newState.toString();
        int i10 = a.f3257a[newState.ordinal()];
        if (i10 == 1) {
            if (mediaEntity == null || (libraryAttributes = mediaEntity.getLibraryAttributes()) == null) {
                return;
            }
            libraryAttributes.setActionButtonState(2);
            return;
        }
        if (i10 == 2) {
            if (mediaEntity != null && (libraryAttributes3 = mediaEntity.getLibraryAttributes()) != null) {
                libraryAttributes3.setDownloaded(true);
            }
            if (mediaEntity == null || (libraryAttributes2 = mediaEntity.getLibraryAttributes()) == null) {
                return;
            }
            libraryAttributes2.setActionButtonState(3);
            return;
        }
        if (i10 != 3 && i10 != 4) {
            newState.toString();
            return;
        }
        if (mediaEntity != null && (libraryAttributes5 = mediaEntity.getLibraryAttributes()) != null) {
            libraryAttributes5.setDownloaded(false);
        }
        if (mediaEntity == null || (libraryAttributes4 = mediaEntity.getLibraryAttributes()) == null) {
            return;
        }
        LibraryAttributes libraryAttributes7 = mediaEntity.getLibraryAttributes();
        libraryAttributes4.setActionButtonState((libraryAttributes7 == null || !libraryAttributes7.getInMyLibrary()) ? 0 : 1);
    }

    /* JADX INFO: renamed from: c */
    public static void m1739c(MediaEntity mediaEntity, EnumC23303d enumC23303d, boolean z10) {
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        int i10 = (libraryAttributes == null || !libraryAttributes.getInMyLibrary()) ? 0 : 1;
        switch (a.f3257a[enumC23303d.ordinal()]) {
            case 1:
            case 5:
            case 6:
                if ((libraryAttributes == null || !libraryAttributes.getIsDownloaded()) && i10 != 0 && libraryAttributes != null) {
                    libraryAttributes.setActionButtonState(8);
                }
                break;
            case 2:
                if (!z10 || i10 != 0) {
                    if (libraryAttributes != null) {
                        libraryAttributes.setDownloaded(true);
                    }
                    if (libraryAttributes != null) {
                        libraryAttributes.setActionButtonState(3);
                    }
                }
                break;
            case 3:
            case 4:
                if (libraryAttributes != null) {
                    libraryAttributes.setDownloaded(false);
                }
                if (libraryAttributes != null) {
                    libraryAttributes.setActionButtonState(i10);
                }
                break;
            default:
                enumC23303d.toString();
                break;
        }
    }
}
