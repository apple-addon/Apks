package androidx.room;

import ai.C8541r;
import android.database.SQLException;
import bi.C10087z;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.room.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1", m24904f = "InvalidationTracker.kt", m24905l = {C13449BR.startMargin, C13449BR.structureController}, m24906m = "invokeSuspend")
public final class C9470M extends AbstractC18781i implements InterfaceC21237p<InterfaceC9464G, Continuation<? super Set<? extends Integer>>, Object> {

    /* JADX INFO: renamed from: a */
    public int f34172a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f34173b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9466I f34174c;

    /* JADX INFO: renamed from: androidx.room.M$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$1", m24904f = "InvalidationTracker.kt", m24905l = {C13449BR.subImageUrl}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC9463F<Set<? extends Integer>>, Continuation<? super Set<? extends Integer>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f34175a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f34176b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C9466I f34177c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C9466I c9466i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f34177c = c9466i;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f34177c, continuation);
            aVar.f34176b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC9463F<Set<? extends Integer>> interfaceC9463F, Continuation<? super Set<? extends Integer>> continuation) {
            return ((a) create(interfaceC9463F, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f34175a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            InterfaceC9463F interfaceC9463F = (InterfaceC9463F) this.f34176b;
            this.f34175a = 1;
            Object objM13816a = C9466I.m13816a(this.f34177c, interfaceC9463F, this);
            return objM13816a == enumC18475a ? enumC18475a : objM13816a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9470M(C9466I c9466i, Continuation<? super C9470M> continuation) {
        super(2, continuation);
        this.f34174c = c9466i;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C9470M c9470m = new C9470M(this.f34174c, continuation);
        c9470m.f34173b = obj;
        return c9470m;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC9464G interfaceC9464G, Continuation<? super Set<? extends Integer>> continuation) {
        return ((C9470M) create(interfaceC9464G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (r8 == r0) goto L19;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC9464G interfaceC9464G;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f34172a;
        C10087z c10087z = C10087z.f36821a;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC9464G = (InterfaceC9464G) this.f34173b;
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return (Set) obj;
            }
            C8541r.m11034b(obj);
            interfaceC9464G = (InterfaceC9464G) this.f34173b;
            this.f34173b = interfaceC9464G;
            this.f34172a = 1;
            obj = interfaceC9464G.mo13814b(this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
            if (!((Boolean) obj).booleanValue()) {
                InterfaceC9464G.a aVar = InterfaceC9464G.a.IMMEDIATE;
                a aVar2 = new a(this.f34174c, null);
                this.f34173b = null;
                this.f34172a = 2;
                obj = interfaceC9464G.mo13813a(aVar, aVar2, this);
            }
        } catch (SQLException unused) {
        }
        return c10087z;
    }
}
