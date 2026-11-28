package Ba;

import J4.C1483x;
import Nj.InterfaceC1721r0;
import com.apple.android.music.R;
import com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction;
import com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider;
import com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor;
import com.apple.mediaservices.amskit.webcontainers.action.AppleBuyAction;
import com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: renamed from: Ba.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0974q implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1180a;

    public /* synthetic */ C0974q(int i10) {
        this.f1180a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f1180a) {
            case 0:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.P(1);
                return Unit.f62964a;
            case 1:
                return Boolean.valueOf(((InterfaceC1721r0) ((Pair) obj).getSecond()).z());
            case 2:
                p447w1.K<Unit> k10 = p447w1.D.f80050A;
                Unit unit = Unit.f62964a;
                ((p447w1.L) obj).d(k10, unit);
                return unit;
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                p140g8.a aVar = new p140g8.a(O1.q.k(34), zBooleanValue ? R.font.semibold : R.font.regular, 20, O1.q.k(41));
                p140g8.a aVar2 = new p140g8.a(O1.q.k(34), zBooleanValue ? R.font.black : R.font.bold, 20, O1.q.k(41));
                p140g8.a aVar3 = new p140g8.a(O1.q.k(28), zBooleanValue ? R.font.semibold : R.font.regular, 20, O1.q.k(34));
                p140g8.a aVar4 = new p140g8.a(O1.q.k(28), zBooleanValue ? R.font.black : R.font.bold, 20, O1.q.k(34));
                p140g8.a aVar5 = new p140g8.a(O1.q.k(22), zBooleanValue ? R.font.semibold : R.font.regular, 20, O1.q.k(28));
                p140g8.a aVar6 = new p140g8.a(O1.q.k(22), zBooleanValue ? R.font.black : R.font.bold, 20, O1.q.k(28));
                p140g8.a aVar7 = new p140g8.a(O1.q.k(22), zBooleanValue ? R.font.bold : R.font.semibold, 20, O1.q.k(28));
                p140g8.a aVar8 = new p140g8.a(O1.q.k(20), zBooleanValue ? R.font.semibold : R.font.medium, 20, O1.q.k(24));
                p140g8.a aVar9 = new p140g8.a(O1.q.k(20), zBooleanValue ? R.font.semibold : R.font.regular, 20, O1.q.k(24));
                p140g8.a aVar10 = new p140g8.a(O1.q.k(20), zBooleanValue ? R.font.black : R.font.bold, 20, O1.q.k(24));
                p140g8.a aVar11 = new p140g8.a(O1.q.k(17), zBooleanValue ? R.font.bold : R.font.semibold, 20, O1.q.k(22));
                p140g8.a aVar12 = new p140g8.a(O1.q.k(17), zBooleanValue ? R.font.black : R.font.bold, 20, O1.q.k(22));
                p140g8.a aVar13 = new p140g8.a(O1.q.k(17), zBooleanValue ? R.font.semibold : R.font.regular, 20, O1.q.k(22));
                p140g8.a aVar14 = new p140g8.a(O1.q.k(15), zBooleanValue ? R.font.semibold : R.font.regular, 20, O1.q.k(20));
                p140g8.a aVar15 = new p140g8.a(O1.q.k(17), zBooleanValue ? R.font.semibold : R.font.bold, 20, O1.q.k(22));
                p140g8.a aVar16 = new p140g8.a(O1.q.k(17), zBooleanValue ? R.font.bold : R.font.semibold, 20, O1.q.k(22));
                p140g8.a aVar17 = new p140g8.a(O1.q.k(16), zBooleanValue ? R.font.bold : R.font.semibold, 20, O1.q.k(21));
                p140g8.a aVar18 = new p140g8.a(O1.q.k(17), zBooleanValue ? R.font.semibold : R.font.regular, 20, O1.q.k(24));
                p140g8.a aVar19 = new p140g8.a(O1.q.k(16), zBooleanValue ? R.font.semibold : R.font.regular, 20, O1.q.k(21));
                p140g8.a aVar20 = new p140g8.a(O1.q.k(16), zBooleanValue ? R.font.black : R.font.bold, 20, O1.q.k(21));
                p140g8.a aVar21 = new p140g8.a(O1.q.k(16), zBooleanValue ? R.font.bold : R.font.semibold, 20, O1.q.k(21));
                p140g8.a aVar22 = new p140g8.a(O1.q.k(15), zBooleanValue ? R.font.semibold : R.font.regular, 20, O1.q.k(20));
                p140g8.a aVar23 = new p140g8.a(O1.q.k(15), zBooleanValue ? R.font.semibold : R.font.medium, 20, O1.q.k(18));
                p140g8.a aVar24 = new p140g8.a(O1.q.k(15), zBooleanValue ? R.font.bold : R.font.semibold, 20, O1.q.k(20));
                p140g8.a aVar25 = new p140g8.a(O1.q.k(15), R.font.bold, 20, O1.q.k(20));
                p140g8.a aVar26 = new p140g8.a(O1.q.k(13), zBooleanValue ? R.font.semibold : R.font.regular, 20, O1.q.k(18));
                p140g8.a aVar27 = new p140g8.a(O1.q.k(13), zBooleanValue ? R.font.semibold : R.font.regular, 20, O1.q.k(20));
                return new p036bc.g(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, aVar18, aVar19, aVar20, aVar21, aVar22, aVar24, aVar25, aVar26, new p140g8.a(O1.q.k(13), zBooleanValue ? R.font.bold : R.font.semibold, 20, O1.q.k(18)), new p140g8.a(O1.q.k(12), zBooleanValue ? R.font.semibold : R.font.regular, 20, O1.q.k(16)), new p140g8.a(O1.q.k(12), zBooleanValue ? R.font.bold : R.font.semibold, 20, O1.q.k(16)), new p140g8.a(O1.q.k(12), zBooleanValue ? R.font.semibold : R.font.regular, 20, O1.q.k(16)), new p140g8.a(O1.q.k(11), zBooleanValue ? R.font.semibold : R.font.regular, 20, O1.q.k(13)), new p140g8.a(O1.q.k(11), zBooleanValue ? R.font.bold : R.font.semibold, 20, O1.q.k(13)), new p140g8.a(O1.q.k(14), zBooleanValue ? R.font.semibold_rounded : R.font.regular_rounded, 16, O1.q.k(34)), new p140g8.a(O1.q.k(18), zBooleanValue ? R.font.semibold : R.font.medium, 20, O1.q.k(23)), new p140g8.a(O1.q.k(26), zBooleanValue ? R.font.semibold : R.font.bold, 20, O1.q.k(32)), new p140g8.a(O1.q.k(46), R.font.bold, 28, 0L), new p140g8.a(O1.q.k(13), zBooleanValue ? R.font.semibold : R.font.medium, 20, O1.q.k(18)), aVar23, aVar27, new p140g8.a(O1.q.k(14), zBooleanValue ? R.font.bold : R.font.semibold, 20, O1.q.k(19)));
            case 4:
                return EmojiDao_Impl.deleteAllRecord$lambda$8("DELETE FROM emoji", (p295o5.a) obj);
            case 5:
                return NativeAnisetteProviderAdaptor.synchronize$lambda$8$lambda$7((INativeAnisetteProvider.SyncResponse) obj);
            case 6:
                return AppleBuyAction.Companion.makeFactory$lambda$1$lambda$0((IWebAction) obj);
            case 7:
                return UICredentialsAuthenticationTask.performCredentialsAuthentication$lambda$8((AuthenticateResult) obj);
            case 8:
                C1483x it = (C1483x) obj;
                kotlin.jvm.internal.l.g(it, "it");
                it.w();
                return Unit.f62964a;
            default:
                p458wc.b.EnumC0873b it2 = (p458wc.b.EnumC0873b) obj;
                kotlin.jvm.internal.l.g(it2, "it");
                return Boolean.valueOf(it2 == p458wc.b.EnumC0873b.INITIALIZED);
        }
    }
}
