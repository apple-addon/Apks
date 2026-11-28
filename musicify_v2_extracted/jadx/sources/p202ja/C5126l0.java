package p202ja;

import Qj.InterfaceC1833h;
import com.apple.android.music.player.O;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.q;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: ja.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5126l0<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f60883a;

    /* JADX INFO: renamed from: ja.l0$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$lyricsLargerTextOptionFlow$$inlined$map$1$2", f = "LyricsPreferencesManager.kt", l = {50}, m = "emit")
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f60884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f60885b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f60884a = obj;
            this.f60885b |= Integer.MIN_VALUE;
            return C5126l0.this.emit(null, this);
        }
    }

    public C5126l0(InterfaceC1833h interfaceC1833h) {
        this.f60883a = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        Object objA;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f60885b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f60885b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f60884a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f60885b;
        if (i11 == 0) {
            r.b(obj2);
            int iIntValue = ((Number) obj).intValue();
            C5120i0 c5120i0 = C5120i0.f60834a;
            try {
                objA = (O) O.a().get(iIntValue);
            } catch (Throwable th2) {
                objA = r.a(th2);
            }
            Object obj3 = O.LYRICS;
            if (objA instanceof q.a) {
                objA = obj3;
            }
            O o10 = (O) objA;
            if (o10 == O.PRONUNCIATION) {
                o10 = O.TRANSLITERATION;
            }
            aVar.f60885b = 1;
            if (this.f60883a.emit(o10, aVar) == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj2);
        }
        return Unit.f62964a;
    }
}
