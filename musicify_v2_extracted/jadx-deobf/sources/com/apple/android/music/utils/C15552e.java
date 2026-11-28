package com.apple.android.music.utils;

import ai.C8540q;
import ai.C8541r;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p210Ji.C2933e;
import p268Mf.C3723c;
import p268Mf.C3725e;
import p268Mf.C3741u;
import p268Mf.C3742v;
import p268Mf.InterfaceC3722b;
import p292Nj.InterfaceC4052G;
import p372Rf.AbstractC5414m;
import p372Rf.C5416o;
import p372Rf.C5417p;
import p452Ve.AbstractC7201k;
import p452Ve.C7190F;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.utils.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.AppIntegrityManager$requestIntegrityToken$2", m24904f = "AppIntegrityManager.kt", m24905l = {42, 45}, m24906m = "invokeSuspend")
public final class C15552e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C8540q<? extends Unit>>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52627a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f52628b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19964F<String> f52629c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15552e(C19964F<String> c19964f, Continuation<? super C15552e> continuation) {
        super(2, continuation);
        this.f52629c = c19964f;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C15552e c15552e = new C15552e(this.f52629c, continuation);
        c15552e.f52628b = obj;
        return c15552e;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C8540q<? extends Unit>> continuation) {
        return ((C15552e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r8v16, types: [T, java.lang.String] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM11033a;
        Throwable thM11032a;
        C19964F<String> c19964f;
        C3723c c3723c;
        Object objM4759e;
        C19964F<String> c19964f2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f52627a;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    C19964F<String> c19964f3 = (C19964F) this.f52628b;
                    C8541r.m11034b(obj);
                    objM4759e = obj;
                    c19964f = c19964f3;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c19964f2 = (C19964F) this.f52628b;
                    C8541r.m11034b(obj);
                }
                c19964f2.f64587a = ((InterfaceC3722b.b) obj).mo5738a();
                objM11033a = Unit.f64582a;
                thM11032a = C8540q.m11032a(objM11033a);
                if (thM11032a == null && (thM11032a instanceof CancellationException)) {
                    throw thM11032a;
                }
                return new C8540q(objM11033a);
            }
            C8541r.m11034b(obj);
            c19964f = this.f52629c;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
            synchronized (C3725e.class) {
                try {
                    if (C3725e.f12640b == null) {
                        Context applicationContext = contextM15193a.getApplicationContext();
                        if (applicationContext != null) {
                            contextM15193a = applicationContext;
                        }
                        C3725e.f12640b = new C3723c(contextM15193a);
                    }
                    c3723c = C3725e.f12640b;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            InterfaceC3722b interfaceC3722b = (InterfaceC3722b) ((C5417p) c3723c.f12639a).mo1280o();
            C19981l.m26524f(interfaceC3722b, "createStandard(...)");
            String str = C15495G.f52482a;
            byte b10 = (byte) (((byte) 2) | 1);
            if (b10 != 3) {
                StringBuilder sb2 = new StringBuilder();
                if ((b10 & 1) == 0) {
                    sb2.append(" cloudProjectNumber");
                }
                if ((b10 & 2) == 0) {
                    sb2.append(" webViewRequestMode");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
            }
            AbstractC7201k abstractC7201kMo5736a = interfaceC3722b.mo5736a(new C3741u());
            C19981l.m26524f(abstractC7201kMo5736a, "prepareIntegrityToken(...)");
            this.f52628b = c19964f;
            this.f52627a = 1;
            objM4759e = C2933e.m4759e(abstractC7201kMo5736a, this);
            if (objM4759e == enumC18475a) {
            }
            return enumC18475a;
            InterfaceC3722b.c cVar = (InterfaceC3722b.c) objM4759e;
            int i11 = AbstractC5414m.f18518c;
            C5416o c5416o = C5416o.f18523g;
            if (c5416o == null) {
                throw new NullPointerException("Null verdictOptOut");
            }
            C7190F c7190fMo5739a = cVar.mo5739a(new C3742v(c5416o));
            C19981l.m26524f(c7190fMo5739a, "request(...)");
            this.f52628b = c19964f;
            this.f52627a = 2;
            Object objM4759e2 = C2933e.m4759e(c7190fMo5739a, this);
            if (objM4759e2 != enumC18475a) {
                C19964F<String> c19964f4 = c19964f;
                obj = objM4759e2;
                c19964f2 = c19964f4;
                c19964f2.f64587a = ((InterfaceC3722b.b) obj).mo5738a();
                objM11033a = Unit.f64582a;
                thM11032a = C8540q.m11032a(objM11033a);
                if (thM11032a == null) {
                }
                return new C8540q(objM11033a);
            }
            return enumC18475a;
        } catch (Throwable th3) {
            objM11033a = C8541r.m11033a(th3);
        }
    }
}
