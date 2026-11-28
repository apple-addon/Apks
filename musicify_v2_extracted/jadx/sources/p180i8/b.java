package p180i8;

import Qj.InterfaceC1833h;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h f59728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FamilyViewModel f59729b;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$organizerDsidFlow$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "FamilyViewModel.kt", l = {53}, m = "emit")
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f59730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f59731b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f59730a = obj;
            this.f59731b |= Integer.MIN_VALUE;
            return b.this.emit(null, this);
        }
    }

    public b(InterfaceC1833h interfaceC1833h, FamilyViewModel familyViewModel) {
        this.f59728a = interfaceC1833h;
        this.f59729b = familyViewModel;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        Long l;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f59731b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f59731b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f59730a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f59731b;
        if (i11 == 0) {
            r.b(obj2);
            ICloudFamily family = ((FamilyMemberDetailsResponse) obj).getFamily();
            if (family != null) {
                l = new Long(family.getOrganizer());
                this.f59729b.setOrganizerDsid(new Long(l.longValue()));
            } else {
                l = null;
            }
            if (l != null) {
                aVar.f59731b = 1;
                if (this.f59728a.emit(l, aVar) == aVar2) {
                    return aVar2;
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
