package M6;

import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.model.CollectionItemView;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f12306f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SVItemInfo.SVItemInfoNativePtr f12307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaLibrary.e f12308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f12309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f12311e;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12312a;

        static {
            int[] iArr = new int[b.values().length];
            f12312a = iArr;
            try {
                iArr[b.ID_TYPE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12312a[b.ID_TYPE_PID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12312a[b.ID_TYPE_SAGA_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12312a[b.ID_TYPE_STORE_ID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12312a[b.ID_TYPE_SUBSCRIPTION_STORE_ID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12312a[b.ID_TYPE_UNIVERSAL_CLOUD_ID.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12312a[b.ID_TYPE_STORE_CLOUD_ID.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum b {
        ID_TYPE_NONE(0),
        ID_TYPE_PID(1),
        ID_TYPE_STORE_ID(2),
        ID_TYPE_SUBSCRIPTION_STORE_ID(3),
        ID_TYPE_STORE_CLOUD_ID(4),
        ID_TYPE_SAGA_ID(5),
        ID_TYPE_UNIVERSAL_CLOUD_ID(6);

        private static b[] allValues = values();
        private int idType;

        b(int i10) {
            this.idType = i10;
        }

        public static b a(int i10) {
            return allValues[i10];
        }

        public final int e() {
            return this.idType;
        }
    }

    public d(MediaLibrary.e eVar, b bVar, long j10) {
        this.f12308b = eVar;
        this.f12309c = bVar;
        this.f12310d = j10;
        this.f12311e = null;
        new SVItemInfo.SVItemInfoNative();
        this.f12307a = SVItemInfo.SVItemInfoNative.create(eVar.e(), bVar.e(), j10);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0038  */
    public static d a(CollectionItemView collectionItemView) {
        MediaLibrary.e eVar;
        if (collectionItemView == null) {
            return null;
        }
        int contentType = collectionItemView.getContentType();
        if (contentType == 26) {
            eVar = MediaLibrary.e.EntityTypeAlbum;
        } else if (contentType == 27 || contentType == 30 || contentType == 31) {
            eVar = MediaLibrary.e.EntityTypeTrack;
        } else if (contentType == 33) {
            eVar = MediaLibrary.e.EntityTypeArtist;
        } else if (contentType != 36) {
            switch (contentType) {
                case 1:
                case 2:
                    eVar = MediaLibrary.e.EntityTypeTrack;
                    break;
                case 3:
                case 5:
                    eVar = MediaLibrary.e.EntityTypeAlbum;
                    break;
                case 4:
                    eVar = MediaLibrary.e.EntityTypeContainer;
                    break;
                case 6:
                    eVar = MediaLibrary.e.EntityTypeAlbumArtist;
                    break;
                case 7:
                    eVar = MediaLibrary.e.EntityTypeComposer;
                    break;
                case 8:
                    eVar = MediaLibrary.e.EntityTypeGenre;
                    break;
                default:
                    eVar = MediaLibrary.e.EntityTypeUnknown;
                    break;
            }
        } else {
            eVar = MediaLibrary.e.EntityTypeTrack;
        }
        if (eVar != MediaLibrary.e.EntityTypeUnknown) {
            return new d(eVar, b.ID_TYPE_PID, collectionItemView.getPersistentId());
        }
        return null;
    }

    public static d b(MediaLibrary.e eVar, String str) {
        return new d(eVar, b.ID_TYPE_UNIVERSAL_CLOUD_ID, str);
    }

    public final MediaLibrary.e c() {
        return MediaLibrary.e.a(this.f12307a.get().entityType());
    }

    public final void d() {
        SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr = this.f12307a;
        if (sVItemInfoNativePtr != null) {
            sVItemInfoNativePtr.deallocate();
            this.f12307a = null;
        }
    }

    public final void e(List<d> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        Iterator<d> it = list.iterator();
        while (it.hasNext()) {
            itemInfoVectorNative.pushBack(it.next().f12307a);
        }
        this.f12307a.get().setFilterByEntities(itemInfoVectorNative);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof d) && ((d) obj).hashCode() == hashCode();
    }

    public final void f(int i10) {
        this.f12307a.get().setPinAction(i10);
    }

    public final void finalize() throws Throwable {
        d();
    }

    public final void g(int i10) {
        this.f12307a.get().setPinOperation(i10);
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        b bVarA = b.a(this.f12307a.get().idType());
        MediaLibrary.e eVarC = c();
        return eVarC.toString() + "-" + bVarA.toString() + "-" + ((bVarA == b.ID_TYPE_STORE_CLOUD_ID || bVarA == b.ID_TYPE_UNIVERSAL_CLOUD_ID) ? this.f12307a.get().itemStoreCloudID() : Long.valueOf(this.f12307a.get().itemID()).toString());
    }

    public d(MediaLibrary.e eVar, b bVar, String str) {
        this.f12308b = eVar;
        this.f12309c = bVar;
        this.f12311e = str;
        this.f12310d = 0L;
        new SVItemInfo.SVItemInfoNative();
        this.f12307a = SVItemInfo.SVItemInfoNative.create(eVar.e(), bVar.e(), str);
    }
}
