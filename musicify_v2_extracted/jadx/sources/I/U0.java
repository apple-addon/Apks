package I;

import J3.C1366x;
import Nj.InterfaceC1721r0;
import com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider;
import com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor;
import com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction;
import com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTaskKt;
import kotlin.Pair;
import kotlin.Unit;
import p507z1.C7032u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6683a;

    public /* synthetic */ U0(int i10) {
        this.f6683a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f6683a) {
            case 0:
                return new C1255o(((Float) obj).floatValue());
            case 1:
                return Boolean.valueOf(((InterfaceC1721r0) ((Pair) obj).getSecond()).z());
            case 2:
                P0.n.f15270a.getClass();
                p447w1.H.i((p447w1.L) obj, P0.n.a.f15272b);
                return Unit.f62964a;
            case 3:
                return EmojiDao_Impl.resetAutoIncrementNumber$lambda$9("DELETE FROM sqlite_sequence WHERE name='emoji'", (p295o5.a) obj);
            case 4:
                X0.c record = (X0.c) obj;
                kotlin.jvm.internal.l.g(record, "$this$record");
                return Unit.f62964a;
            case 5:
                return NativeAnisetteProviderAdaptor.startProvisioning$lambda$13$lambda$12((INativeAnisetteProvider.StartProvisionResponse) obj);
            case 6:
                return PlayStoreBuyAction.json$lambda$3((gk.g) obj);
            case 7:
                return UICredentialsAuthenticationTaskKt.userInfoSequence$lambda$1((AMSException) obj);
            case 8:
                return Unit.f62964a;
            case 9:
                C7032u c7032u = (C7032u) obj;
                StringBuilder sb2 = new StringBuilder("[");
                sb2.append(c7032u.f86411b);
                sb2.append(", ");
                return C1366x.d(sb2, c7032u.f86412c, ')');
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new K1.e(((Integer) obj).intValue());
        }
    }
}
