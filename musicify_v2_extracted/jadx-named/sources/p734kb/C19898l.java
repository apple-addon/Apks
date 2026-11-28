package p734kb;

import com.apple.android.music.library2.C12860j;
import com.apple.android.music.model.serialization.GsonFactory;
import com.apple.android.music.playback.queue.LookupType;
import com.google.gson.Gson;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import p270Mh.C3747a;

/* JADX INFO: renamed from: kb.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19898l {
    /* JADX INFO: renamed from: a */
    public static final Gson m26353a(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1097452282) {
            if (iHashCode != -309474065) {
                Gson gsonCreateProductGson = GsonFactory.createProductGson();
                C19981l.m26524f(gsonCreateProductGson, "createProductGson(...)");
                return gsonCreateProductGson;
            }
            Gson gsonCreateProductGson2 = GsonFactory.createProductGson();
            C19981l.m26524f(gsonCreateProductGson2, "createProductGson(...)");
            return gsonCreateProductGson2;
        }
        if (str.equals(LookupType.LOCKUP)) {
            Gson gsonCreateLockupGson = GsonFactory.createLockupGson();
            C19981l.m26524f(gsonCreateLockupGson, "createLockupGson(...)");
            return gsonCreateLockupGson;
        }
        Gson gsonCreateGson = GsonFactory.createGson();
        C19981l.m26524f(gsonCreateGson, "createGson(...)");
        return gsonCreateGson;
    }

    /* JADX INFO: renamed from: b */
    public static final C3747a m26354b(Collection itemIds) {
        C19981l.m26525g(itemIds, "itemIds");
        return m26355c(itemIds, null, 6);
    }

    /* JADX INFO: renamed from: c */
    public static C3747a m26355c(Collection collection, String str, int i10) {
        if ((i10 & 2) != 0) {
            str = LookupType.LOCKUP;
        }
        return new C3747a(new C12860j(collection, str));
    }
}
