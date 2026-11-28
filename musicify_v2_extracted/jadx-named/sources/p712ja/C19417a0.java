package p712ja;

import ai.C8541r;
import com.apple.android.medialibrary.library.MediaLibrary;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: ja.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19417a0 implements InterfaceC4864g<MediaLibrary.EnumC10497b> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f62221a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19412Y f62222b;

    /* JADX INFO: renamed from: ja.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4866h f62223a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19412Y f62224b;

        /* JADX INFO: renamed from: ja.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LibraryPreferencesManager$addToPlaylistsBehaviorFlow$$inlined$map$1$2", m24904f = "LibraryPreferencesManager.kt", m24905l = {50}, m24906m = "emit")
        public static final class C26231a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f62225a;

            /* JADX INFO: renamed from: b */
            public int f62226b;

            public C26231a(Continuation continuation) {
                super(continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f62225a = obj;
                this.f62226b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC4866h interfaceC4866h, C19412Y c19412y) {
            this.f62223a = interfaceC4866h;
            this.f62224b = c19412y;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            C26231a c26231a;
            if (continuation instanceof C26231a) {
                c26231a = (C26231a) continuation;
                int i10 = c26231a.f62226b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26231a.f62226b = i10 - Integer.MIN_VALUE;
                } else {
                    c26231a = new C26231a(continuation);
                }
            } else {
                c26231a = new C26231a(continuation);
            }
            Object obj2 = c26231a.f62225a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26231a.f62226b;
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                int iIntValue = ((Number) obj).intValue();
                C19412Y c19412y = C19412Y.f62180a;
                this.f62224b.getClass();
                MediaLibrary.EnumC10497b[] enumC10497bArrValues = MediaLibrary.EnumC10497b.values();
                MediaLibrary.EnumC10497b enumC10497b = (iIntValue < 0 || iIntValue >= enumC10497bArrValues.length) ? C19412Y.f62167C : enumC10497bArrValues[iIntValue];
                c26231a.f62226b = 1;
                if (this.f62223a.emit(enumC10497b, c26231a) == enumC18475a) {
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

    public C19417a0(InterfaceC4864g interfaceC4864g, C19412Y c19412y) {
        this.f62221a = interfaceC4864g;
        this.f62222b = c19412y;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super MediaLibrary.EnumC10497b> interfaceC4866h, Continuation continuation) {
        Object objCollect = this.f62221a.collect(new a(interfaceC4866h, this.f62222b), continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }
}
