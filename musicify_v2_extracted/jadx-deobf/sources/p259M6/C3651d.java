package p259M6;

import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.model.CollectionItemView;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: M6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3651d implements Serializable {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f12458f = 0;

    /* JADX INFO: renamed from: a */
    public SVItemInfo.SVItemInfoNativePtr f12459a;

    /* JADX INFO: renamed from: b */
    public final MediaLibrary.EnumC10500e f12460b;

    /* JADX INFO: renamed from: c */
    public final b f12461c;

    /* JADX INFO: renamed from: d */
    public final long f12462d;

    /* JADX INFO: renamed from: e */
    public final String f12463e;

    /* JADX INFO: renamed from: M6.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12464a;

        static {
            int[] iArr = new int[b.values().length];
            f12464a = iArr;
            try {
                iArr[b.ID_TYPE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12464a[b.ID_TYPE_PID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12464a[b.ID_TYPE_SAGA_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12464a[b.ID_TYPE_STORE_ID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12464a[b.ID_TYPE_SUBSCRIPTION_STORE_ID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12464a[b.ID_TYPE_UNIVERSAL_CLOUD_ID.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12464a[b.ID_TYPE_STORE_CLOUD_ID.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: M6.d$b */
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

        /* JADX INFO: renamed from: a */
        public static b m5653a(int i10) {
            return allValues[i10];
        }

        /* JADX INFO: renamed from: e */
        public final int m5654e() {
            return this.idType;
        }
    }

    public C3651d(MediaLibrary.EnumC10500e enumC10500e, b bVar, long j10) {
        this.f12460b = enumC10500e;
        this.f12461c = bVar;
        this.f12462d = j10;
        this.f12463e = null;
        new SVItemInfo.SVItemInfoNative();
        this.f12459a = SVItemInfo.SVItemInfoNative.create(enumC10500e.m15108e(), bVar.m5654e(), j10);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0038  */
    /* JADX INFO: renamed from: a */
    public static C3651d m5646a(CollectionItemView collectionItemView) {
        MediaLibrary.EnumC10500e enumC10500e;
        if (collectionItemView == null) {
            return null;
        }
        int contentType = collectionItemView.getContentType();
        if (contentType == 26) {
            enumC10500e = MediaLibrary.EnumC10500e.EntityTypeAlbum;
        } else if (contentType == 27 || contentType == 30 || contentType == 31) {
            enumC10500e = MediaLibrary.EnumC10500e.EntityTypeTrack;
        } else if (contentType == 33) {
            enumC10500e = MediaLibrary.EnumC10500e.EntityTypeArtist;
        } else if (contentType != 36) {
            switch (contentType) {
                case 1:
                case 2:
                    enumC10500e = MediaLibrary.EnumC10500e.EntityTypeTrack;
                    break;
                case 3:
                case 5:
                    enumC10500e = MediaLibrary.EnumC10500e.EntityTypeAlbum;
                    break;
                case 4:
                    enumC10500e = MediaLibrary.EnumC10500e.EntityTypeContainer;
                    break;
                case 6:
                    enumC10500e = MediaLibrary.EnumC10500e.EntityTypeAlbumArtist;
                    break;
                case 7:
                    enumC10500e = MediaLibrary.EnumC10500e.EntityTypeComposer;
                    break;
                case 8:
                    enumC10500e = MediaLibrary.EnumC10500e.EntityTypeGenre;
                    break;
                default:
                    enumC10500e = MediaLibrary.EnumC10500e.EntityTypeUnknown;
                    break;
            }
        } else {
            enumC10500e = MediaLibrary.EnumC10500e.EntityTypeTrack;
        }
        if (enumC10500e != MediaLibrary.EnumC10500e.EntityTypeUnknown) {
            return new C3651d(enumC10500e, b.ID_TYPE_PID, collectionItemView.getPersistentId());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static C3651d m5647b(MediaLibrary.EnumC10500e enumC10500e, String str) {
        return new C3651d(enumC10500e, b.ID_TYPE_UNIVERSAL_CLOUD_ID, str);
    }

    /* JADX INFO: renamed from: c */
    public final MediaLibrary.EnumC10500e m5648c() {
        return MediaLibrary.EnumC10500e.m15107a(this.f12459a.get().entityType());
    }

    /* JADX INFO: renamed from: d */
    public final void m5649d() {
        SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr = this.f12459a;
        if (sVItemInfoNativePtr != null) {
            sVItemInfoNativePtr.deallocate();
            this.f12459a = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5650e(List<C3651d> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        Iterator<C3651d> it = list.iterator();
        while (it.hasNext()) {
            itemInfoVectorNative.pushBack(it.next().f12459a);
        }
        this.f12459a.get().setFilterByEntities(itemInfoVectorNative);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof C3651d) && ((C3651d) obj).hashCode() == hashCode();
    }

    /* JADX INFO: renamed from: f */
    public final void m5651f(int i10) {
        this.f12459a.get().setPinAction(i10);
    }

    public final void finalize() throws Throwable {
        m5649d();
    }

    /* JADX INFO: renamed from: g */
    public final void m5652g(int i10) {
        this.f12459a.get().setPinOperation(i10);
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        b bVarM5653a = b.m5653a(this.f12459a.get().idType());
        MediaLibrary.EnumC10500e enumC10500eM5648c = m5648c();
        return enumC10500eM5648c.toString() + "-" + bVarM5653a.toString() + "-" + ((bVarM5653a == b.ID_TYPE_STORE_CLOUD_ID || bVarM5653a == b.ID_TYPE_UNIVERSAL_CLOUD_ID) ? this.f12459a.get().itemStoreCloudID() : Long.valueOf(this.f12459a.get().itemID()).toString());
    }

    public C3651d(MediaLibrary.EnumC10500e enumC10500e, b bVar, String str) {
        this.f12460b = enumC10500e;
        this.f12461c = bVar;
        this.f12463e = str;
        this.f12462d = 0L;
        new SVItemInfo.SVItemInfoNative();
        this.f12459a = SVItemInfo.SVItemInfoNative.create(enumC10500e.m15108e(), bVar.m5654e(), str);
    }
}
