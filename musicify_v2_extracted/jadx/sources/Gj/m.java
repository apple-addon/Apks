package Gj;

import android.content.Context;
import com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment;
import com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel;
import com.apple.android.music.player2.EnumC3996m;
import com.apple.android.music.player2.EnumC3999p;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5565c;

    public /* synthetic */ m(Object obj, int i10, Object obj2) {
        this.f5563a = i10;
        this.f5564b = obj;
        this.f5565c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f5565c;
        Object obj2 = this.f5564b;
        switch (this.f5563a) {
            case 0:
                return ((n) obj2).b((String) obj);
            case 1:
                ((Pj.h) obj2).e(obj);
                return Unit.f62964a;
            case 2:
                return J2.a.d((Context) obj2, (String) obj);
            case 3:
                int i10 = FamilyMemberDetailsFragment.f43384e;
                FamilyMemberDetailsFragment familyMemberDetailsFragment = (FamilyMemberDetailsFragment) obj2;
                familyMemberDetailsFragment.x1().performAction(familyMemberDetailsFragment.t1(), (FamilyMemberDetailsViewModel.b) obj);
                return Unit.f62964a;
            case 4:
                ((p308oi.p) obj2).invoke(EnumC3996m.SUBTITLES, Integer.valueOf(((EnumC3999p) obj).getId()));
                return Unit.f62964a;
            default:
                ((p308oi.a) obj2).invoke();
                ((p069d1.a) obj).a(13);
                return Unit.f62964a;
        }
    }
}
