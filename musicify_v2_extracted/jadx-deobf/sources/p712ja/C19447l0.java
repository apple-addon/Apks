package p712ja;

import ai.C8540q;
import ai.C8541r;
import com.apple.android.music.player.EnumC13614O;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: ja.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19447l0<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4866h f62467a;

    /* JADX INFO: renamed from: ja.l0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LyricsPreferencesManager$lyricsLargerTextOptionFlow$$inlined$map$1$2", m24904f = "LyricsPreferencesManager.kt", m24905l = {50}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f62468a;

        /* JADX INFO: renamed from: b */
        public int f62469b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f62468a = obj;
            this.f62469b |= Integer.MIN_VALUE;
            return C19447l0.this.emit(null, this);
        }
    }

    public C19447l0(InterfaceC4866h interfaceC4866h) {
        this.f62467a = interfaceC4866h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        Object objM11033a;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f62469b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f62469b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f62468a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f62469b;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            int iIntValue = ((Number) obj).intValue();
            C19441i0 c19441i0 = C19441i0.f62417a;
            try {
                objM11033a = (EnumC13614O) EnumC13614O.m17257a().get(iIntValue);
            } catch (Throwable th2) {
                objM11033a = C8541r.m11033a(th2);
            }
            Object obj3 = EnumC13614O.LYRICS;
            if (objM11033a instanceof C8540q.a) {
                objM11033a = obj3;
            }
            EnumC13614O enumC13614O = (EnumC13614O) objM11033a;
            if (enumC13614O == EnumC13614O.PRONUNCIATION) {
                enumC13614O = EnumC13614O.TRANSLITERATION;
            }
            aVar.f62469b = 1;
            if (this.f62467a.emit(enumC13614O, aVar) == enumC18475a) {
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
