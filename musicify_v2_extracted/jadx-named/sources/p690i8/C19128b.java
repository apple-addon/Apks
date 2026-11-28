package p690i8;

import ai.C8541r;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: i8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19128b<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4866h f61296a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FamilyViewModel f61297b;

    /* JADX INFO: renamed from: i8.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.viewmodel.FamilyViewModel$organizerDsidFlow$1$invokeSuspend$$inlined$mapNotNull$1$2", m24904f = "FamilyViewModel.kt", m24905l = {53}, m24906m = "emit")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f61298a;

        /* JADX INFO: renamed from: b */
        public int f61299b;

        public a(Continuation continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f61298a = obj;
            this.f61299b |= Integer.MIN_VALUE;
            return C19128b.this.emit(null, this);
        }
    }

    public C19128b(InterfaceC4866h interfaceC4866h, FamilyViewModel familyViewModel) {
        this.f61296a = interfaceC4866h;
        this.f61297b = familyViewModel;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        a aVar;
        Long l;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f61299b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f61299b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj2 = aVar.f61298a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f61299b;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            ICloudFamily family = ((FamilyMemberDetailsResponse) obj).getFamily();
            if (family != null) {
                l = new Long(family.getOrganizer());
                this.f61297b.setOrganizerDsid(new Long(l.longValue()));
            } else {
                l = null;
            }
            if (l != null) {
                aVar.f61299b = 1;
                if (this.f61296a.emit(l, aVar) == enumC18475a) {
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
