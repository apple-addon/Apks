package p032Ba;

import com.apple.android.music.R;
import com.apple.android.music.data.emoji.p584db.dao.EmojiDao_Impl;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction;
import com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider;
import com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor;
import com.apple.mediaservices.amskit.webcontainers.action.AppleBuyAction;
import com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p292Nj.InterfaceC4124r0;
import p295O1.C4303q;
import p438V0.InterfaceC6967M;
import p568bc.C9922g;
import p656g8.C18688a;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p921w1.C24245D;
import p921w1.C24252K;
import p921w1.InterfaceC24253L;
import p932wc.InterfaceC24677b;

/* JADX INFO: renamed from: Ba.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0331q implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1162a;

    public /* synthetic */ C0331q(int i10) {
        this.f1162a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f1162a) {
            case 0:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9346P(1);
                return Unit.f64582a;
            case 1:
                return Boolean.valueOf(((InterfaceC4124r0) ((Pair) obj).getSecond()).mo6136z());
            case 2:
                C24252K<Unit> c24252k = C24245D.f81873A;
                Unit unit = Unit.f64582a;
                ((InterfaceC24253L) obj).mo11527d(c24252k, unit);
                return unit;
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C18688a c18688a = new C18688a(C4303q.m6512k(34), zBooleanValue ? R.font.semibold : R.font.regular, 20, C4303q.m6512k(41));
                C18688a c18688a2 = new C18688a(C4303q.m6512k(34), zBooleanValue ? R.font.black : R.font.bold, 20, C4303q.m6512k(41));
                C18688a c18688a3 = new C18688a(C4303q.m6512k(28), zBooleanValue ? R.font.semibold : R.font.regular, 20, C4303q.m6512k(34));
                C18688a c18688a4 = new C18688a(C4303q.m6512k(28), zBooleanValue ? R.font.black : R.font.bold, 20, C4303q.m6512k(34));
                C18688a c18688a5 = new C18688a(C4303q.m6512k(22), zBooleanValue ? R.font.semibold : R.font.regular, 20, C4303q.m6512k(28));
                C18688a c18688a6 = new C18688a(C4303q.m6512k(22), zBooleanValue ? R.font.black : R.font.bold, 20, C4303q.m6512k(28));
                C18688a c18688a7 = new C18688a(C4303q.m6512k(22), zBooleanValue ? R.font.bold : R.font.semibold, 20, C4303q.m6512k(28));
                C18688a c18688a8 = new C18688a(C4303q.m6512k(20), zBooleanValue ? R.font.semibold : R.font.medium, 20, C4303q.m6512k(24));
                C18688a c18688a9 = new C18688a(C4303q.m6512k(20), zBooleanValue ? R.font.semibold : R.font.regular, 20, C4303q.m6512k(24));
                C18688a c18688a10 = new C18688a(C4303q.m6512k(20), zBooleanValue ? R.font.black : R.font.bold, 20, C4303q.m6512k(24));
                C18688a c18688a11 = new C18688a(C4303q.m6512k(17), zBooleanValue ? R.font.bold : R.font.semibold, 20, C4303q.m6512k(22));
                C18688a c18688a12 = new C18688a(C4303q.m6512k(17), zBooleanValue ? R.font.black : R.font.bold, 20, C4303q.m6512k(22));
                C18688a c18688a13 = new C18688a(C4303q.m6512k(17), zBooleanValue ? R.font.semibold : R.font.regular, 20, C4303q.m6512k(22));
                C18688a c18688a14 = new C18688a(C4303q.m6512k(15), zBooleanValue ? R.font.semibold : R.font.regular, 20, C4303q.m6512k(20));
                C18688a c18688a15 = new C18688a(C4303q.m6512k(17), zBooleanValue ? R.font.semibold : R.font.bold, 20, C4303q.m6512k(22));
                C18688a c18688a16 = new C18688a(C4303q.m6512k(17), zBooleanValue ? R.font.bold : R.font.semibold, 20, C4303q.m6512k(22));
                C18688a c18688a17 = new C18688a(C4303q.m6512k(16), zBooleanValue ? R.font.bold : R.font.semibold, 20, C4303q.m6512k(21));
                C18688a c18688a18 = new C18688a(C4303q.m6512k(17), zBooleanValue ? R.font.semibold : R.font.regular, 20, C4303q.m6512k(24));
                C18688a c18688a19 = new C18688a(C4303q.m6512k(16), zBooleanValue ? R.font.semibold : R.font.regular, 20, C4303q.m6512k(21));
                C18688a c18688a20 = new C18688a(C4303q.m6512k(16), zBooleanValue ? R.font.black : R.font.bold, 20, C4303q.m6512k(21));
                C18688a c18688a21 = new C18688a(C4303q.m6512k(16), zBooleanValue ? R.font.bold : R.font.semibold, 20, C4303q.m6512k(21));
                C18688a c18688a22 = new C18688a(C4303q.m6512k(15), zBooleanValue ? R.font.semibold : R.font.regular, 20, C4303q.m6512k(20));
                C18688a c18688a23 = new C18688a(C4303q.m6512k(15), zBooleanValue ? R.font.semibold : R.font.medium, 20, C4303q.m6512k(18));
                C18688a c18688a24 = new C18688a(C4303q.m6512k(15), zBooleanValue ? R.font.bold : R.font.semibold, 20, C4303q.m6512k(20));
                C18688a c18688a25 = new C18688a(C4303q.m6512k(15), R.font.bold, 20, C4303q.m6512k(20));
                C18688a c18688a26 = new C18688a(C4303q.m6512k(13), zBooleanValue ? R.font.semibold : R.font.regular, 20, C4303q.m6512k(18));
                C18688a c18688a27 = new C18688a(C4303q.m6512k(13), zBooleanValue ? R.font.semibold : R.font.regular, 20, C4303q.m6512k(20));
                return new C9922g(c18688a, c18688a2, c18688a3, c18688a4, c18688a5, c18688a6, c18688a7, c18688a8, c18688a9, c18688a10, c18688a11, c18688a12, c18688a13, c18688a14, c18688a15, c18688a16, c18688a17, c18688a18, c18688a19, c18688a20, c18688a21, c18688a22, c18688a24, c18688a25, c18688a26, new C18688a(C4303q.m6512k(13), zBooleanValue ? R.font.bold : R.font.semibold, 20, C4303q.m6512k(18)), new C18688a(C4303q.m6512k(12), zBooleanValue ? R.font.semibold : R.font.regular, 20, C4303q.m6512k(16)), new C18688a(C4303q.m6512k(12), zBooleanValue ? R.font.bold : R.font.semibold, 20, C4303q.m6512k(16)), new C18688a(C4303q.m6512k(12), zBooleanValue ? R.font.semibold : R.font.regular, 20, C4303q.m6512k(16)), new C18688a(C4303q.m6512k(11), zBooleanValue ? R.font.semibold : R.font.regular, 20, C4303q.m6512k(13)), new C18688a(C4303q.m6512k(11), zBooleanValue ? R.font.bold : R.font.semibold, 20, C4303q.m6512k(13)), new C18688a(C4303q.m6512k(14), zBooleanValue ? R.font.semibold_rounded : R.font.regular_rounded, 16, C4303q.m6512k(34)), new C18688a(C4303q.m6512k(18), zBooleanValue ? R.font.semibold : R.font.medium, 20, C4303q.m6512k(23)), new C18688a(C4303q.m6512k(26), zBooleanValue ? R.font.semibold : R.font.bold, 20, C4303q.m6512k(32)), new C18688a(C4303q.m6512k(46), R.font.bold, 28, 0L), new C18688a(C4303q.m6512k(13), zBooleanValue ? R.font.semibold : R.font.medium, 20, C4303q.m6512k(18)), c18688a23, c18688a27, new C18688a(C4303q.m6512k(14), zBooleanValue ? R.font.bold : R.font.semibold, 20, C4303q.m6512k(19)));
            case 4:
                return EmojiDao_Impl.deleteAllRecord$lambda$8("DELETE FROM emoji", (InterfaceC21050a) obj);
            case 5:
                return NativeAnisetteProviderAdaptor.synchronize$lambda$8$lambda$7((INativeAnisetteProvider.SyncResponse) obj);
            case 6:
                return AppleBuyAction.Companion.makeFactory$lambda$1$lambda$0((IWebAction) obj);
            case 7:
                return UICredentialsAuthenticationTask.performCredentialsAuthentication$lambda$8((AuthenticateResult) obj);
            case 8:
                C2806x it = (C2806x) obj;
                C19981l.m26525g(it, "it");
                it.mo4135w();
                return Unit.f64582a;
            default:
                InterfaceC24677b.b it2 = (InterfaceC24677b.b) obj;
                C19981l.m26525g(it2, "it");
                return Boolean.valueOf(it2 == InterfaceC24677b.b.INITIALIZED);
        }
    }
}
