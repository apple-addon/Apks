package p487Xa;

import ai.C8541r;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p324P9.C4589a;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: Xa.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7769r<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4866h f26524a;

    /* JADX INFO: renamed from: Xa.r$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.SocialProfileCache$1$invokeSuspend$$inlined$filter$1$2", m24904f = "SocialProfileCache.kt", m24905l = {50}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f26525a;

        /* JADX INFO: renamed from: b */
        public int f26526b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f26525a = obj;
            this.f26526b |= Integer.MIN_VALUE;
            return C7769r.this.emit(null, this);
        }
    }

    public C7769r(InterfaceC4866h interfaceC4866h) {
        this.f26524a = interfaceC4866h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f26526b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f26526b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f26525a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f26526b;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            if (((C4589a) obj).f15516a == EnumC15618e.ACCOUNT_CHANGE) {
                aVar.f26526b = 1;
                if (this.f26524a.emit(obj, aVar) == enumC18475a) {
                    return enumC18475a;
                }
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
