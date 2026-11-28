package com.apple.android.music.icloud2.fragment;

import androidx.work.impl.utils.C9558b;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.model.AddNewMemberViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.InterfaceC5512A;
import p398T0.C6219A;
import p398T0.C6222D;
import p548a9.C8462s;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23818g;

/* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12518b implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6219A f44662a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AddNewMemberFragment f44663b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f44664c;

    public C12518b(C6219A c6219a, AddNewMemberFragment addNewMemberFragment, InterfaceC25623t0 interfaceC25623t0) {
        this.f44662a = c6219a;
        this.f44663b = addNewMemberFragment;
        this.f44664c = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A PreferenceCard = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(PreferenceCard, "$this$PreferenceCard");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8504a = C6222D.m8504a(InterfaceC4280i.a.f14547a, this.f44662a);
            int i10 = AddNewMemberFragment.f44502g;
            InterfaceC25623t0 interfaceC25623t0 = this.f44664c;
            String str = ((AddNewMemberViewModel.C12531c) interfaceC25623t0.getValue()).f44687a;
            AddNewMemberFragment addNewMemberFragment = this.f44663b;
            AddNewMemberViewModel addNewMemberViewModelM16369A1 = addNewMemberFragment.m16369A1();
            interfaceC25604n2.mo31810P(-1415612382);
            boolean zMo31797C = interfaceC25604n2.mo31797C(addNewMemberViewModelM16369A1);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                C12517a c12517a = new C12517a(1, addNewMemberViewModelM16369A1, AddNewMemberViewModel.class, "search", "search(Ljava/lang/String;)V", 0);
                interfaceC25604n2.mo31830t(c12517a);
                objMo31795A = c12517a;
            }
            interfaceC25604n2.mo31804J();
            String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.family_invite_search_contact_hint);
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) ((InterfaceC23818g) objMo31795A);
            interfaceC25604n2.mo31810P(-1415599434);
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0) | interfaceC25604n2.mo31797C(addNewMemberFragment);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = new C9558b(addNewMemberFragment, 1, interfaceC25623t0);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C8462s.m10971c(str, interfaceC21233l, null, interfaceC4280iM8504a, null, strM6520s, false, 6, 7, (InterfaceC21222a) objMo31795A2, null, interfaceC25604n2, 113246208, 0, 1108);
        }
        return Unit.f64582a;
    }
}
