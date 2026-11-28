package p180i8;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f59724a;

    /* JADX INFO: renamed from: i8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$1$invokeSuspend$$inlined$filter$1$2", f = "FamilyViewModel.kt", l = {50}, m = "emit")
    public static final class C0704a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f59725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f59726b;

        public C0704a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f59725a = obj;
            this.f59726b |= Integer.MIN_VALUE;
            return a.this.emit(null, this);
        }
    }

    public a(InterfaceC1833h interfaceC1833h) {
        this.f59724a = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        C0704a c0704a;
        if (continuation instanceof C0704a) {
            c0704a = (C0704a) continuation;
            int i10 = c0704a.f59726b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0704a.f59726b = i10 - Integer.MIN_VALUE;
            } else {
                c0704a = new C0704a(continuation);
            }
        } else {
            c0704a = new C0704a(continuation);
        }
        Object obj2 = c0704a.f59725a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c0704a.f59726b;
        if (i11 == 0) {
            r.b(obj2);
            if (((P9.a) obj).f15327a == com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE) {
                c0704a.f59726b = 1;
                if (this.f59724a.emit(obj, c0704a) == aVar) {
                    return aVar;
                }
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
