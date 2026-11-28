package Sa;

import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel;
import kotlin.Unit;
import p132g0.C4984b;
import p338q8.AbstractC6074q4;

/* JADX INFO: renamed from: Sa.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2143q implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19307c;

    public /* synthetic */ C2143q(DialogHostFragment dialogHostFragment, DialogHostFragment.b bVar, AbstractC6074q4 abstractC6074q4) {
        this.f19305a = 1;
        this.f19306b = bVar;
        this.f19307c = abstractC6074q4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f19307c;
        Object obj2 = this.f19306b;
        switch (this.f19305a) {
            case 0:
                return DownloadLocationSettingsViewModel.getPreferenceItems$lambda$3$lambda$2((DownloadLocationSettingsViewModel) obj2, (com.apple.android.music.download.g) obj);
            case 1:
                String str = DialogHostFragment.f38410d;
                ((DialogHostFragment.b) obj2).onDestroyActionMode();
                ((AbstractC6074q4) obj).q0(false);
                return Unit.f62964a;
            case 2:
                ((com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c.b) obj2).onDestroy((androidx.lifecycle.C) obj);
                return Unit.f62964a;
            case 3:
                ((Aa.m) obj2).invoke((Oa.d) obj);
                return Unit.f62964a;
            default:
                C4984b c4984b = (C4984b) obj2;
                M0.s sVar = c4984b.f58397f;
                N5.B b10 = new N5.B((p172i0.h) obj, 10);
                kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
                c4984b.f58396e.c("dataBuilder", sVar, new L1.i(f10, 4, b10));
                T t9 = f10.f62969a;
                if (t9 != 0) {
                    return (p090e0.c) t9;
                }
                kotlin.jvm.internal.l.m("result");
                throw null;
        }
    }

    public /* synthetic */ C2143q(Object obj, int i10, Object obj2) {
        this.f19305a = i10;
        this.f19306b = obj;
        this.f19307c = obj2;
    }
}
