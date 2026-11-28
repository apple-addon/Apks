package p567b9;

import com.apple.android.music.icloud2.fragment.FamilyInfoFragment;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: b9.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment", m24904f = "FamilyInfoFragment.kt", m24905l = {132}, m24906m = "onFamilyDetails")
public final class C9857I extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public FamilyInfoFragment f35973a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f35974b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ FamilyInfoFragment f35975c;

    /* JADX INFO: renamed from: d */
    public int f35976d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9857I(FamilyInfoFragment familyInfoFragment, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35975c = familyInfoFragment;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35974b = obj;
        this.f35976d |= Integer.MIN_VALUE;
        return FamilyInfoFragment.m16375x1(this.f35975c, null, this);
    }
}
