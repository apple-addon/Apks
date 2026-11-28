package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: ja.c1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19424c1 implements InterfaceC4864g<String> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f62354a;

    /* JADX INFO: renamed from: ja.c1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4866h f62355a;

        /* JADX INFO: renamed from: ja.c1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$cipOfferProductCodeOrNullFlow$$inlined$map$1$2", m24904f = "SubscriptionPreferencesManager.kt", m24905l = {50}, m24906m = "emit")
        public static final class C26232a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f62356a;

            /* JADX INFO: renamed from: b */
            public int f62357b;

            public C26232a(Continuation continuation) {
                super(continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f62356a = obj;
                this.f62357b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC4866h interfaceC4866h) {
            this.f62355a = interfaceC4866h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            C26232a c26232a;
            if (continuation instanceof C26232a) {
                c26232a = (C26232a) continuation;
                int i10 = c26232a.f62357b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26232a.f62357b = i10 - Integer.MIN_VALUE;
                } else {
                    c26232a = new C26232a(continuation);
                }
            } else {
                c26232a = new C26232a(continuation);
            }
            Object obj2 = c26232a.f62356a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26232a.f62357b;
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                String str = (String) obj;
                if (str.length() == 0) {
                    str = null;
                }
                c26232a.f62357b = 1;
                if (this.f62355a.emit(str, c26232a) == enumC18475a) {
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

    public C19424c1(InterfaceC4864g interfaceC4864g) {
        this.f62354a = interfaceC4864g;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super String> interfaceC4866h, Continuation continuation) {
        Object objCollect = this.f62354a.collect(new a(interfaceC4866h), continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }
}
