package com.apple.android.music.icloud2.fragment;

import S.A;
import T0.D;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.model.AddNewMemberViewModel;
import kotlin.Unit;
import p011a9.s;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements q<A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T0.A f43444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AddNewMemberFragment f43445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f43446c;

    public b(T0.A a10, AddNewMemberFragment addNewMemberFragment, InterfaceC7000t0 interfaceC7000t0) {
        this.f43444a = a10;
        this.f43445b = addNewMemberFragment;
        this.f43446c = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        A PreferenceCard = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(PreferenceCard, "$this$PreferenceCard");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i iVarA = D.a(O0.i.a.f14365a, this.f43444a);
            int i10 = AddNewMemberFragment.f43284g;
            InterfaceC7000t0 interfaceC7000t0 = this.f43446c;
            String str = ((AddNewMemberViewModel.c) interfaceC7000t0.getValue()).f43469a;
            AddNewMemberFragment addNewMemberFragment = this.f43445b;
            AddNewMemberViewModel addNewMemberViewModelA1 = addNewMemberFragment.A1();
            interfaceC6988n2.P(-1415612382);
            boolean zC = interfaceC6988n2.C(addNewMemberViewModelA1);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                a aVar = new a(1, addNewMemberViewModelA1, AddNewMemberViewModel.class, "search", "search(Ljava/lang/String;)V", 0);
                interfaceC6988n2.t(aVar);
                objA = aVar;
            }
            interfaceC6988n2.J();
            String strS = O1.q.s(interfaceC6988n2, R.string.family_invite_search_contact_hint);
            p308oi.l lVar = (p308oi.l) ((p445vi.g) objA);
            interfaceC6988n2.P(-1415599434);
            boolean zO = interfaceC6988n2.O(interfaceC7000t0) | interfaceC6988n2.C(addNewMemberFragment);
            Object objA2 = interfaceC6988n2.A();
            if (zO || objA2 == c0912a) {
                objA2 = new androidx.work.impl.utils.b(addNewMemberFragment, 1, interfaceC7000t0);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            s.c(str, lVar, null, iVarA, null, strS, false, 6, 7, (p308oi.a) objA2, null, interfaceC6988n2, 113246208, 0, 1108);
        }
        return Unit.f62964a;
    }
}
