package p362R5;

import com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment;
import com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel;
import kotlin.Unit;
import p383S5.AbstractC5742i;
import p710j8.C19329C;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: R5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5021a implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17144a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17145b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f17146c;

    public /* synthetic */ C5021a(Object obj, int i10, Object obj2) {
        this.f17144a = i10;
        this.f17145b = obj;
        this.f17146c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f17144a) {
            case 0:
                AbstractC5023c abstractC5023c = (AbstractC5023c) this.f17145b;
                Object obj = (C5022b.a) this.f17146c;
                AbstractC5742i<T> abstractC5742i = abstractC5023c.f17152a;
                abstractC5742i.getClass();
                synchronized (abstractC5742i.f19375c) {
                    if (abstractC5742i.f19376d.remove(obj) && abstractC5742i.f19376d.isEmpty()) {
                        abstractC5742i.mo8298d();
                    }
                    break;
                }
                return Unit.f64582a;
            case 1:
                int i10 = FamilyMemberDetailsFragment.f44602e;
                FamilyMemberDetailsFragment familyMemberDetailsFragment = (FamilyMemberDetailsFragment) this.f17145b;
                familyMemberDetailsFragment.m16381x1().performAction(familyMemberDetailsFragment.m14175t1(), (FamilyMemberDetailsViewModel.EnumC12547b) this.f17146c);
                return Unit.f64582a;
            default:
                ((InterfaceC21233l) this.f17145b).invoke((C19329C) this.f17146c);
                return Unit.f64582a;
        }
    }
}
