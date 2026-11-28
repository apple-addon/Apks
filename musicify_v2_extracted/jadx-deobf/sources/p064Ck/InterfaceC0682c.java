package p064Ck;

import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p293O.C4171O;
import p293O.C4178S;
import p293O.C4219i0;
import p683i1.InterfaceC19043E;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ck.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC0682c {

    /* JADX INFO: renamed from: Ck.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0682c {

        /* JADX INFO: renamed from: a */
        public static final a f2301a = new a();

        @Override // p064Ck.InterfaceC0682c
        /* JADX INFO: renamed from: a */
        public final Object mo1284a(InterfaceC19043E interfaceC19043E, C0688f c0688f, C0690g c0690g, C0692h c0692h, InterfaceC21237p interfaceC21237p, Continuation continuation) {
            float f10 = C4178S.f14026a;
            Object objM6373b = C4219i0.m6373b(interfaceC19043E, new C4171O(c0688f, c0690g, c0692h, interfaceC21237p, null), continuation);
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (objM6373b != enumC18475a) {
                objM6373b = Unit.f64582a;
            }
            return objM6373b == enumC18475a ? objM6373b : Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ck.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC0682c {

        /* JADX INFO: renamed from: a */
        public static final b f2302a = new b();

        @Override // p064Ck.InterfaceC0682c
        /* JADX INFO: renamed from: a */
        public final Object mo1284a(InterfaceC19043E interfaceC19043E, C0688f c0688f, C0690g c0690g, C0692h c0692h, InterfaceC21237p interfaceC21237p, Continuation continuation) {
            Object objM6333e = C4178S.m6333e(interfaceC19043E, c0688f, c0690g, c0692h, interfaceC21237p, continuation);
            return objM6333e == EnumC18475a.COROUTINE_SUSPENDED ? objM6333e : Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    Object mo1284a(InterfaceC19043E interfaceC19043E, C0688f c0688f, C0690g c0690g, C0692h c0692h, InterfaceC21237p interfaceC21237p, Continuation continuation);
}
