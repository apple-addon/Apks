package p033b9;

import com.apple.android.music.icloud2.fragment.FamilyInfoFragment;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment", f = "FamilyInfoFragment.kt", l = {132}, m = "onFamilyDetails")
public final class I extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FamilyInfoFragment f35426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f35427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FamilyInfoFragment f35428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35429d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(FamilyInfoFragment familyInfoFragment, c cVar) {
        super(cVar);
        this.f35428c = familyInfoFragment;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35427b = obj;
        this.f35429d |= Integer.MIN_VALUE;
        return FamilyInfoFragment.x1(this.f35428c, null, this);
    }
}
