package p224kb;

import Mh.a;
import com.apple.android.music.library2.C3652j;
import com.apple.android.music.model.serialization.GsonFactory;
import com.apple.android.music.playback.queue.LookupType;
import com.google.gson.Gson;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l {
    public static final Gson a(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1097452282) {
            if (iHashCode != -309474065) {
                Gson gsonCreateProductGson = GsonFactory.createProductGson();
                kotlin.jvm.internal.l.f(gsonCreateProductGson, "createProductGson(...)");
                return gsonCreateProductGson;
            }
            Gson gsonCreateProductGson2 = GsonFactory.createProductGson();
            kotlin.jvm.internal.l.f(gsonCreateProductGson2, "createProductGson(...)");
            return gsonCreateProductGson2;
        }
        if (str.equals(LookupType.LOCKUP)) {
            Gson gsonCreateLockupGson = GsonFactory.createLockupGson();
            kotlin.jvm.internal.l.f(gsonCreateLockupGson, "createLockupGson(...)");
            return gsonCreateLockupGson;
        }
        Gson gsonCreateGson = GsonFactory.createGson();
        kotlin.jvm.internal.l.f(gsonCreateGson, "createGson(...)");
        return gsonCreateGson;
    }

    public static final a b(Collection itemIds) {
        kotlin.jvm.internal.l.g(itemIds, "itemIds");
        return c(itemIds, null, 6);
    }

    public static a c(Collection collection, String str, int i10) {
        if ((i10 & 2) != 0) {
            str = LookupType.LOCKUP;
        }
        return new a(new C3652j(collection, str));
    }
}
