package p457wb;

import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import kotlin.jvm.internal.l;
import p150gi.c;
import p476xb.a;
import p476xb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82283a;

    public s(String str) {
        this.f82283a = str;
    }

    @Override // p476xb.d
    public final Object a(a aVar, c cVar) {
        Oc.c.h().e();
        String str = this.f82283a;
        SingleLiveEventObservable<G7.a> singleLiveEventObservable = StoreListener.f51171a;
        StoreListener.b(new G7.a(14, str, false));
        return d.a.Success;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!s.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.OpenUrlAction");
        return l.c(this.f82283a, ((s) obj).f82283a);
    }

    public final int hashCode() {
        return this.f82283a.hashCode();
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.OpenURL;
    }
}
