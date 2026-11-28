package p712ja;

import ai.C8541r;
import com.apple.android.medialibrary.library.MediaLibrary;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: ja.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19414Z<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4866h f62210a;

    /* JADX INFO: renamed from: ja.Z$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LibraryPreferencesManager$addToFavoritesBehaviorFlow$$inlined$map$1$2", m24904f = "LibraryPreferencesManager.kt", m24905l = {50}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f62211a;

        /* JADX INFO: renamed from: b */
        public int f62212b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f62211a = obj;
            this.f62212b |= Integer.MIN_VALUE;
            return C19414Z.this.emit(null, this);
        }
    }

    public C19414Z(InterfaceC4866h interfaceC4866h) {
        this.f62210a = interfaceC4866h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f62212b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f62212b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f62211a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f62212b;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            int iIntValue = ((Number) obj).intValue();
            MediaLibrary.EnumC10496a[] enumC10496aArrValues = MediaLibrary.EnumC10496a.values();
            MediaLibrary.EnumC10496a enumC10496a = (iIntValue < 0 || iIntValue >= enumC10496aArrValues.length) ? C19412Y.f62169E : enumC10496aArrValues[iIntValue];
            aVar.f62212b = 1;
            if (this.f62210a.emit(enumC10496a, aVar) == enumC18475a) {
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
