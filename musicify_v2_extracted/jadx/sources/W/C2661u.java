package W;

import I.C1231c;
import V0.C2558y;
import android.text.TextUtils;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment;
import java.time.Instant;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p242la.C5322b;
import p268mh.InterfaceC5518o;
import p268mh.InterfaceC5519p;
import p268mh.InterfaceC5520q;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: W.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2661u implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24621c;

    public /* synthetic */ C2661u(Object obj, int i10, Object obj2) {
        this.f24619a = i10;
        this.f24620b = obj;
        this.f24621c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v25, types: [androidx.lifecycle.B, oa.e] */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f24620b;
        Object obj3 = this.f24621c;
        switch (this.f24619a) {
            case 0:
                ((Y0.e) obj2).h(((Number) ((C1231c) obj).d()).floatValue());
                ((C2659s) obj3).f24582c.invoke();
                return Unit.f62964a;
            case 1:
                Y5.b.AbstractC0289b.C0290b error = (Y5.b.AbstractC0289b.C0290b) obj;
                kotlin.jvm.internal.l.g(error, "error");
                error.f26729b.f59582c.getMessage();
                String str = (String) ((InterfaceC7000t0) obj3).getValue();
                MediaEntity mediaEntity = (MediaEntity) obj2;
                com.apple.android.music.common.N n10 = com.apple.android.music.common.N.INSTANCE;
                mediaEntity.getTitle();
                com.apple.android.music.common.N.INSTANCE.getClass();
                String strT = com.apple.android.music.common.N.t(mediaEntity);
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strT)) {
                    p179i7.j.INSTANCE.v(strT);
                }
                return Unit.f62964a;
            case 2:
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((InterfaceC7000t0) obj3).setValue(it);
                ((ProfileSetupStepFragment) obj2).h1().setHasProfileChanged(true);
                return Unit.f62964a;
            case 3:
                InterfaceC5518o hazeEffect = (InterfaceC5518o) obj;
                kotlin.jvm.internal.l.g(hazeEffect, "$this$hazeEffect");
                List<Pair<Float, C2558y>> list = C5322b.f63858a;
                hazeEffect.G1();
                hazeEffect.J0();
                hazeEffect.j1((InterfaceC5519p) obj2);
                V0.d0 brush = (V0.d0) obj3;
                kotlin.jvm.internal.l.g(brush, "brush");
                hazeEffect.l0(new InterfaceC5520q.a(brush));
                return Unit.f62964a;
            default:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj3;
                ?? r10 = new androidx.lifecycle.A() { // from class: oa.e
                    @Override // androidx.lifecycle.A
                    public final void i(C c10, AbstractC2922u.a aVar) {
                        if (aVar == AbstractC2922u.a.ON_RESUME) {
                            interfaceC7000t0.setValue(Instant.now());
                        }
                    }
                };
                androidx.lifecycle.C c10 = (androidx.lifecycle.C) obj2;
                c10.getLifecycle().a(r10);
                return new oa.f.e(c10, r10);
        }
    }
}
