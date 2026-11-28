package p712ja;

import ai.C8540q;
import ai.C8541r;
import com.apple.android.music.model.subscription.MusicStatus;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: ja.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19430e1 implements InterfaceC4864g<MusicStatus> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f62383a;

    /* JADX INFO: renamed from: ja.e1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4866h f62384a;

        /* JADX INFO: renamed from: ja.e1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$subscriptionStatusFlow$$inlined$map$1$2", m24904f = "SubscriptionPreferencesManager.kt", m24905l = {50}, m24906m = "emit")
        public static final class C26233a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f62385a;

            /* JADX INFO: renamed from: b */
            public int f62386b;

            public C26233a(Continuation continuation) {
                super(continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f62385a = obj;
                this.f62386b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC4866h interfaceC4866h) {
            this.f62384a = interfaceC4866h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            C26233a c26233a;
            Object objM11033a;
            MusicStatus musicStatus;
            if (continuation instanceof C26233a) {
                c26233a = (C26233a) continuation;
                int i10 = c26233a.f62386b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26233a.f62386b = i10 - Integer.MIN_VALUE;
                } else {
                    c26233a = new C26233a(continuation);
                }
            } else {
                c26233a = new C26233a(continuation);
            }
            Object obj2 = c26233a.f62385a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26233a.f62386b;
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                String str = (String) obj;
                C19418a1.f62237a.getClass();
                if (str.length() == 0) {
                    musicStatus = MusicStatus.DISABLED;
                } else {
                    try {
                        objM11033a = MusicStatus.valueOf(str);
                    } catch (Throwable th2) {
                        objM11033a = C8541r.m11033a(th2);
                    }
                    Object obj3 = MusicStatus.DISABLED;
                    if (objM11033a instanceof C8540q.a) {
                        objM11033a = obj3;
                    }
                    musicStatus = (MusicStatus) objM11033a;
                }
                c26233a.f62386b = 1;
                if (this.f62384a.emit(musicStatus, c26233a) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj2);
            }
            return Unit.f64582a;
        }
    }

    public C19430e1(InterfaceC4864g interfaceC4864g) {
        this.f62383a = interfaceC4864g;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super MusicStatus> interfaceC4866h, Continuation continuation) {
        Object objCollect = this.f62383a.collect(new a(interfaceC4866h), continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }
}
