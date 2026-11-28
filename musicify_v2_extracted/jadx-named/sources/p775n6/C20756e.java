package p775n6;

import ai.C8541r;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9130B;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import p292Nj.C4111l;

/* JADX INFO: renamed from: n6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20756e {
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, androidx.lifecycle.B, n6.d] */
    /* JADX INFO: renamed from: a */
    public static final Object m27346a(AbstractC9187u abstractC9187u, AbstractC18775c abstractC18775c) throws Throwable {
        C20754c c20754c;
        AbstractC9187u abstractC9187u2;
        C19964F c19964f;
        Throwable th2;
        AbstractC9187u abstractC9187u3;
        InterfaceC9130B interfaceC9130B;
        InterfaceC9130B interfaceC9130B2;
        if (abstractC18775c instanceof C20754c) {
            c20754c = (C20754c) abstractC18775c;
            int i10 = c20754c.f67393d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20754c.f67393d = i10 - Integer.MIN_VALUE;
            } else {
                c20754c = new C20754c(abstractC18775c);
            }
        } else {
            c20754c = new C20754c(abstractC18775c);
        }
        Object obj = c20754c.f67392c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20754c.f67393d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f = c20754c.f67391b;
            abstractC9187u2 = c20754c.f67390a;
            try {
                C8541r.m11034b(obj);
                abstractC9187u3 = abstractC9187u2;
                interfaceC9130B2 = (InterfaceC9130B) c19964f.f64587a;
                if (interfaceC9130B2 != null) {
                    abstractC9187u3.mo12772d(interfaceC9130B2);
                }
                return Unit.f64582a;
            } catch (Throwable th3) {
                th2 = th3;
                interfaceC9130B = (InterfaceC9130B) c19964f.f64587a;
                if (interfaceC9130B != null) {
                    abstractC9187u2.mo12772d(interfaceC9130B);
                }
                throw th2;
            }
        }
        C8541r.m11034b(obj);
        if (abstractC9187u.mo12770b().m12827a(AbstractC9187u.b.STARTED)) {
            return Unit.f64582a;
        }
        C19964F c19964f2 = new C19964F();
        try {
            c20754c.f67390a = abstractC9187u;
            c20754c.f67391b = c19964f2;
            c20754c.f67393d = 1;
            C4111l c4111l = new C4111l(1, C12957W.m16698c(c20754c));
            c4111l.m6245s();
            ?? c20755d = new C20755d(c4111l);
            c19964f2.f64587a = c20755d;
            abstractC9187u.mo12769a(c20755d);
            if (c4111l.m6244r() == enumC18475a) {
                return enumC18475a;
            }
            abstractC9187u3 = abstractC9187u;
            c19964f = c19964f2;
            interfaceC9130B2 = (InterfaceC9130B) c19964f.f64587a;
            if (interfaceC9130B2 != null) {
                abstractC9187u3.mo12772d(interfaceC9130B2);
            }
            return Unit.f64582a;
        } catch (Throwable th4) {
            abstractC9187u2 = abstractC9187u;
            c19964f = c19964f2;
            th2 = th4;
            interfaceC9130B = (InterfaceC9130B) c19964f.f64587a;
            if (interfaceC9130B != null) {
                abstractC9187u2.mo12772d(interfaceC9130B);
            }
            throw th2;
        }
    }
}
