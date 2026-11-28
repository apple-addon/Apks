package p202ja;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import com.apple.android.medialibrary.library.MediaLibrary;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: ja.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5104a0 implements InterfaceC1832g<MediaLibrary.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f60643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y f60644b;

    /* JADX INFO: renamed from: ja.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h f60645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y f60646b;

        /* JADX INFO: renamed from: ja.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "com.apple.android.music.preferences.LibraryPreferencesManager$addToPlaylistsBehaviorFlow$$inlined$map$1$2", f = "LibraryPreferencesManager.kt", l = {50}, m = "emit")
        public static final class C0723a extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f60647a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f60648b;

            public C0723a(Continuation continuation) {
                super(continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f60647a = obj;
                this.f60648b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC1833h interfaceC1833h, Y y10) {
            this.f60645a = interfaceC1833h;
            this.f60646b = y10;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            C0723a c0723a;
            if (continuation instanceof C0723a) {
                c0723a = (C0723a) continuation;
                int i10 = c0723a.f60648b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0723a.f60648b = i10 - Integer.MIN_VALUE;
                } else {
                    c0723a = new C0723a(continuation);
                }
            } else {
                c0723a = new C0723a(continuation);
            }
            Object obj2 = c0723a.f60647a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = c0723a.f60648b;
            if (i11 == 0) {
                r.b(obj2);
                int iIntValue = ((Number) obj).intValue();
                Y y10 = Y.f60604a;
                this.f60646b.getClass();
                MediaLibrary.b[] bVarArrValues = MediaLibrary.b.values();
                MediaLibrary.b bVar = (iIntValue < 0 || iIntValue >= bVarArrValues.length) ? Y.f60591C : bVarArrValues[iIntValue];
                c0723a.f60648b = 1;
                if (this.f60645a.emit(bVar, c0723a) == aVar) {
                    return aVar;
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

    public C5104a0(InterfaceC1832g interfaceC1832g, Y y10) {
        this.f60643a = interfaceC1832g;
        this.f60644b = y10;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super MediaLibrary.b> interfaceC1833h, Continuation continuation) {
        Object objCollect = this.f60643a.collect(new a(interfaceC1833h, this.f60644b), continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }
}
