package p822q0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import p170I.C2098c;
import p170I.C2118i1;
import p170I.C2134o;
import p295O1.C4292f;
import p335Q.C4702d;
import p335Q.C4705g;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4711m;

/* JADX INFO: renamed from: q0.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21774X {

    /* JADX INFO: renamed from: a */
    public float f70742a;

    /* JADX INFO: renamed from: b */
    public float f70743b;

    /* JADX INFO: renamed from: c */
    public float f70744c;

    /* JADX INFO: renamed from: d */
    public float f70745d;

    /* JADX INFO: renamed from: e */
    public final C2098c<C4292f, C2134o> f70746e;

    /* JADX INFO: renamed from: f */
    public InterfaceC4708j f70747f;

    /* JADX INFO: renamed from: g */
    public InterfaceC4708j f70748g;

    public C21774X(float f10, float f11, float f12, float f13) {
        this.f70742a = f10;
        this.f70743b = f11;
        this.f70744c = f12;
        this.f70745d = f13;
        this.f70746e = new C2098c<>(new C4292f(f10), C2118i1.f6835c, null, 12);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, kotlin.Unit] */
    /* JADX INFO: renamed from: a */
    public final Object m28478a(InterfaceC4708j interfaceC4708j, AbstractC18775c abstractC18775c) {
        C21770V c21770v;
        float f10;
        C2098c<C4292f, C2134o> c2098c = this.f70746e;
        if (abstractC18775c instanceof C21770V) {
            c21770v = (C21770V) abstractC18775c;
            int i10 = c21770v.f70730d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21770v.f70730d = i10 - Integer.MIN_VALUE;
            } else {
                c21770v = new C21770V(this, abstractC18775c);
            }
        } else {
            c21770v = new C21770V(this, abstractC18775c);
        }
        Object obj = c21770v.f70728b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21770v.f70730d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                if (interfaceC4708j instanceof InterfaceC4711m.b) {
                    f10 = this.f70743b;
                } else if (interfaceC4708j instanceof C4705g) {
                    f10 = this.f70744c;
                } else {
                    f10 = interfaceC4708j instanceof C4702d ? this.f70745d : this.f70742a;
                }
                this.f70748g = interfaceC4708j;
                if (!C4292f.m6472e(((C4292f) c2098c.f6784e.getValue()).f14580a, f10)) {
                    InterfaceC4708j interfaceC4708j2 = this.f70747f;
                    c21770v.f70727a = interfaceC4708j;
                    c21770v.f70730d = 1;
                    if (C21757O.m28473a(c2098c, f10, interfaceC4708j2, interfaceC4708j, c21770v) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4708j = c21770v.f70727a;
                C8541r.m11034b(obj);
            }
            this.f70747f = interfaceC4708j;
            this = Unit.f64582a;
            return this;
        } catch (Throwable th2) {
            this.f70747f = interfaceC4708j;
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final Object m28479b(AbstractC18775c abstractC18775c) {
        C21772W c21772w;
        float f10;
        if (abstractC18775c instanceof C21772W) {
            c21772w = (C21772W) abstractC18775c;
            int i10 = c21772w.f70734c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21772w.f70734c = i10 - Integer.MIN_VALUE;
            } else {
                c21772w = new C21772W(this, abstractC18775c);
            }
        } else {
            c21772w = new C21772W(this, abstractC18775c);
        }
        Object obj = c21772w.f70732a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21772w.f70734c;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4708j interfaceC4708j = this.f70748g;
                if (interfaceC4708j instanceof InterfaceC4711m.b) {
                    f10 = this.f70743b;
                } else if (interfaceC4708j instanceof C4705g) {
                    f10 = this.f70744c;
                } else {
                    f10 = interfaceC4708j instanceof C4702d ? this.f70745d : this.f70742a;
                }
                C2098c<C4292f, C2134o> c2098c = this.f70746e;
                if (!C4292f.m6472e(((C4292f) c2098c.f6784e.getValue()).f14580a, f10)) {
                    C4292f c4292f = new C4292f(f10);
                    c21772w.f70734c = 1;
                    if (c2098c.m3482e(c4292f, c21772w) == enumC18475a) {
                        return enumC18475a;
                    }
                }
                return Unit.f64582a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            this.f70747f = this.f70748g;
            return Unit.f64582a;
        } catch (Throwable th2) {
            this.f70747f = this.f70748g;
            throw th2;
        }
    }
}
