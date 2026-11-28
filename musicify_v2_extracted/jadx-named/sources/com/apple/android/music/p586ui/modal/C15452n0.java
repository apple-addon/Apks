package com.apple.android.music.p586ui.modal;

import ai.C8541r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4075S;
import p292Nj.InterfaceC4052G;
import p603dc.C18089d;
import p766mb.InterfaceC20601a;
import p803oi.InterfaceC21237p;
import p958xh.C25151Q;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberPlaylistEditBottomSheetState$4$1", m24904f = "CustomBottomSheet.kt", m24905l = {C13449BR.menuItem, C13449BR.message}, m24906m = "invokeSuspend")
public final class C15452n0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52354a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f52355b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f52356c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f52357d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0 f52358e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0 f52359f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15452n0(boolean z10, boolean z11, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, Continuation continuation) {
        super(2, continuation);
        this.f52355b = z10;
        this.f52356c = z11;
        this.f52357d = interfaceC25623t0;
        this.f52358e = interfaceC25623t1;
        this.f52359f = interfaceC25623t2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InterfaceC25623t0 interfaceC25623t0 = this.f52358e;
        InterfaceC25623t0 interfaceC25623t1 = this.f52359f;
        return new C15452n0(this.f52355b, this.f52356c, this.f52357d, interfaceC25623t0, interfaceC25623t1, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15452n0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        if (p958xh.C25151Q.m31287a(r7, r1, r6) == r0) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52354a;
        InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f52357d;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            interfaceC25623t0.setValue(Boolean.TRUE);
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        if (this.f52355b) {
            float f10 = C15458p0.f52370a;
            if (((String) this.f52358e.getValue()).length() == 0 && this.f52356c && !interfaceC25623t0.getValue().booleanValue()) {
                InterfaceC20601a interfaceC20601aM24080a = C18089d.m24080a();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                if (interfaceC20601aM24080a.mo27164g(AppleMusicApplication.C10541a.m15193a())) {
                    this.f52354a = 1;
                    if (C4075S.m6178b(500L, this) != enumC18475a) {
                    }
                    return enumC18475a;
                }
            }
        }
        return Unit.f64582a;
        float f11 = C15458p0.f52370a;
        C25151Q c25151q = (C25151Q) this.f52359f.getValue();
        EnumC15469u0 enumC15469u0 = EnumC15469u0.HALF_EXPANDED;
        this.f52354a = 2;
    }
}
