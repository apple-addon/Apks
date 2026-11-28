package p170I;

import com.apple.android.music.data.emoji.p584db.dao.EmojiDao_Impl;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider;
import com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor;
import com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction;
import com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTaskKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p195J3.C2533x;
import p214K1.C3073e;
import p292Nj.InterfaceC4124r0;
import p315P0.InterfaceC4568n;
import p478X0.InterfaceC7566c;
import p660gk.C18812g;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p985z1.C25690u;

/* JADX INFO: renamed from: I.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2081U0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6748a;

    public /* synthetic */ C2081U0(int i10) {
        this.f6748a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f6748a) {
            case 0:
                return new C2134o(((Float) obj).floatValue());
            case 1:
                return Boolean.valueOf(((InterfaceC4124r0) ((Pair) obj).getSecond()).mo6136z());
            case 2:
                InterfaceC4568n.f15459a.getClass();
                C24249H.m30469i((InterfaceC24253L) obj, InterfaceC4568n.a.f15461b);
                return Unit.f64582a;
            case 3:
                return EmojiDao_Impl.resetAutoIncrementNumber$lambda$9("DELETE FROM sqlite_sequence WHERE name='emoji'", (InterfaceC21050a) obj);
            case 4:
                InterfaceC7566c record = (InterfaceC7566c) obj;
                C19981l.m26525g(record, "$this$record");
                return Unit.f64582a;
            case 5:
                return NativeAnisetteProviderAdaptor.startProvisioning$lambda$13$lambda$12((INativeAnisetteProvider.StartProvisionResponse) obj);
            case 6:
                return PlayStoreBuyAction.json$lambda$3((C18812g) obj);
            case 7:
                return UICredentialsAuthenticationTaskKt.userInfoSequence$lambda$1((AMSException) obj);
            case 8:
                return Unit.f64582a;
            case 9:
                C25690u c25690u = (C25690u) obj;
                StringBuilder sb2 = new StringBuilder("[");
                sb2.append(c25690u.f88329b);
                sb2.append(", ");
                return C2533x.m4043d(sb2, c25690u.f88330c, ')');
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C3073e(((Integer) obj).intValue());
        }
    }
}
