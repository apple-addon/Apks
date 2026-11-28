package p534Zg;

import ai.C8541r;
import android.app.Application;
import android.content.Context;
import android.os.Messenger;
import bh.C10044f;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kg.C19945f;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p195J3.C2491c;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p551ah.C8515a;
import p551ah.InterfaceC8517c;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Zg.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8328l {

    /* JADX INFO: renamed from: a */
    public final C19945f f28929a;

    /* JADX INFO: renamed from: b */
    public final C10044f f28930b;

    /* JADX INFO: renamed from: Zg.l$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.google.firebase.sessions.FirebaseSessions$1", m24904f = "FirebaseSessions.kt", m24905l = {45, 49}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f28931a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC18310e f28933c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC8313I f28934d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC18310e interfaceC18310e, InterfaceC8313I interfaceC8313I, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f28933c = interfaceC18310e;
            this.f28934d = interfaceC8313I;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C8328l.this.new a(this.f28933c, this.f28934d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
        
            if (r6.m14311b(r5) == r0) goto L25;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            boolean zBooleanValue;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f28931a;
            C8328l c8328l = C8328l.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C8515a c8515a = C8515a.f29489a;
                this.f28931a = 1;
                obj = c8515a.m11025b(this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C10044f c10044f = c8328l.f28930b;
            Boolean boolM1516b = c10044f.f36744a.m1516b();
            if (boolM1516b != null) {
                zBooleanValue = boolM1516b.booleanValue();
            } else {
                Boolean boolM14306a = c10044f.f36745b.m14306a();
                zBooleanValue = boolM14306a != null ? boolM14306a.booleanValue() : true;
            }
            if (zBooleanValue) {
                InterfaceC18310e interfaceC18310e = this.f28933c;
                C8310F c8310f = new C8310F(interfaceC18310e);
                this.f28934d.mo10863a(new Messenger(new C8310F.a(interfaceC18310e)), c8310f.f28872d);
                C8315K.f28879a.getClass();
                C8315K.f28881c = c8310f;
                if (C8315K.f28880b) {
                    C8315K.f28880b = false;
                    c8310f.m10861b(1);
                }
                C19945f c19945f = c8328l.f28929a;
                C2491c c2491c = new C2491c(4);
                c19945f.m26416a();
                c19945f.f64519j.add(c2491c);
            }
            return Unit.f64582a;
            Collection collectionValues = ((Map) obj).values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!((InterfaceC8517c) it.next()).mo11026a());
                C10044f c10044f2 = c8328l.f28930b;
                this.f28931a = 2;
            }
            return Unit.f64582a;
        }
    }

    public C8328l(C19945f c19945f, C10044f c10044f, InterfaceC18310e interfaceC18310e, InterfaceC8313I interfaceC8313I) {
        this.f28929a = c19945f;
        this.f28930b = c10044f;
        c19945f.m26416a();
        Context applicationContext = c19945f.f64510a.getApplicationContext();
        if (!(applicationContext instanceof Application)) {
            applicationContext.getClass().toString();
        } else {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(C8315K.f28879a);
            C4101g.m6221c(C4054H.m6142a(interfaceC18310e), null, null, new a(interfaceC18310e, interfaceC8313I, null), 3);
        }
    }
}
