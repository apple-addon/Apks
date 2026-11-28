package p457W;

import android.text.TextUtils;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment;
import java.time.Instant;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20219b;
import mh.InterfaceC20696o;
import mh.InterfaceC20697p;
import mh.InterfaceC20698q;
import p170I.C2098c;
import p438V0.AbstractC6987d0;
import p438V0.C7017y;
import p498Y0.C7880e;
import p503Y5.C7919b;
import p689i7.EnumC19125j;
import p795oa.C21150f;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: W.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7354u implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24941a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f24942b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f24943c;

    public /* synthetic */ C7354u(Object obj, int i10, Object obj2) {
        this.f24941a = i10;
        this.f24942b = obj;
        this.f24943c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v25, types: [androidx.lifecycle.B, oa.e] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f24942b;
        Object obj3 = this.f24943c;
        switch (this.f24941a) {
            case 0:
                ((C7880e) obj2).m10327h(((Number) ((C2098c) obj).m3481d()).floatValue());
                ((C7350s) obj3).f24903c.invoke();
                return Unit.f64582a;
            case 1:
                C7919b.b.C26068b error = (C7919b.b.C26068b) obj;
                C19981l.m26525g(error, "error");
                error.f27092b.f61145c.getMessage();
                String str = (String) ((InterfaceC25623t0) obj3).getValue();
                MediaEntity mediaEntity = (MediaEntity) obj2;
                EnumC11551N enumC11551N = EnumC11551N.INSTANCE;
                mediaEntity.getTitle();
                EnumC11551N.INSTANCE.getClass();
                String strM15826t = EnumC11551N.m15826t(mediaEntity);
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strM15826t)) {
                    EnumC19125j.INSTANCE.m25368v(strM15826t);
                }
                return Unit.f64582a;
            case 2:
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                ((InterfaceC25623t0) obj3).setValue(it);
                ((ProfileSetupStepFragment) obj2).m19151h1().setHasProfileChanged(true);
                return Unit.f64582a;
            case 3:
                InterfaceC20696o hazeEffect = (InterfaceC20696o) obj;
                C19981l.m26525g(hazeEffect, "$this$hazeEffect");
                List<Pair<Float, C7017y>> list = C20219b.f65492a;
                hazeEffect.mo27241G1();
                hazeEffect.mo27242J0();
                hazeEffect.mo27244j1((InterfaceC20697p) obj2);
                AbstractC6987d0 brush = (AbstractC6987d0) obj3;
                C19981l.m26525g(brush, "brush");
                hazeEffect.mo27245l0(new InterfaceC20698q.a(brush));
                return Unit.f64582a;
            default:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                final InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj3;
                ?? r10 = new InterfaceC9129A() { // from class: oa.e
                    @Override // androidx.lifecycle.InterfaceC9129A
                    /* JADX INFO: renamed from: i */
                    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
                        if (aVar == AbstractC9187u.a.ON_RESUME) {
                            interfaceC25623t0.setValue(Instant.now());
                        }
                    }
                };
                InterfaceC9131C interfaceC9131C = (InterfaceC9131C) obj2;
                interfaceC9131C.getLifecycle().mo12769a(r10);
                return new C21150f.e(interfaceC9131C, r10);
        }
    }
}
