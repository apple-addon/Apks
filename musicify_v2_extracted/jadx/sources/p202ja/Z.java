package p202ja;

import Qj.InterfaceC1833h;
import com.apple.android.medialibrary.library.MediaLibrary;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f60632a;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.preferences.LibraryPreferencesManager$addToFavoritesBehaviorFlow$$inlined$map$1$2", f = "LibraryPreferencesManager.kt", l = {50}, m = "emit")
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f60633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f60634b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f60633a = obj;
            this.f60634b |= Integer.MIN_VALUE;
            return Z.this.emit(null, this);
        }
    }

    public Z(InterfaceC1833h interfaceC1833h) {
        this.f60632a = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f60634b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f60634b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f60633a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f60634b;
        if (i11 == 0) {
            r.b(obj2);
            int iIntValue = ((Number) obj).intValue();
            MediaLibrary.a[] aVarArrValues = MediaLibrary.a.values();
            MediaLibrary.a aVar3 = (iIntValue < 0 || iIntValue >= aVarArrValues.length) ? Y.f60593E : aVarArrValues[iIntValue];
            aVar.f60634b = 1;
            if (this.f60632a.emit(aVar3, aVar) == aVar2) {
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
