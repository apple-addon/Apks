package p388Sa;

import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0107m;
import p235L1.C3439i;
import p253M0.C3586s;
import p279N5.C3847B;
import p304Oa.EnumC4427d;
import p610e0.C18218c;
import p648g0.C18596b;
import p682i0.InterfaceC19036h;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22598q4;

/* JADX INFO: renamed from: Sa.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5812q implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19552a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19553b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19554c;

    public /* synthetic */ C5812q(DialogHostFragment dialogHostFragment, DialogHostFragment.InterfaceC10660b interfaceC10660b, AbstractC22598q4 abstractC22598q4) {
        this.f19552a = 1;
        this.f19553b = interfaceC10660b;
        this.f19554c = abstractC22598q4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f19554c;
        Object obj2 = this.f19553b;
        switch (this.f19552a) {
            case 0:
                return DownloadLocationSettingsViewModel.getPreferenceItems$lambda$3$lambda$2((DownloadLocationSettingsViewModel) obj2, (EnumC12368g) obj);
            case 1:
                String str = DialogHostFragment.f39579d;
                ((DialogHostFragment.InterfaceC10660b) obj2).onDestroyActionMode();
                ((AbstractC22598q4) obj).mo29024q0(false);
                return Unit.f64582a;
            case 2:
                ((C11934a.c.b) obj2).onDestroy((InterfaceC9131C) obj);
                return Unit.f64582a;
            case 3:
                ((C0107m) obj2).invoke((EnumC4427d) obj);
                return Unit.f64582a;
            default:
                C18596b c18596b = (C18596b) obj2;
                C3586s c3586s = c18596b.f59948f;
                C3847B c3847b = new C3847B((InterfaceC19036h) obj, 10);
                C19964F c19964f = new C19964F();
                c18596b.f59947e.m5563c("dataBuilder", c3586s, new C3439i(c19964f, 4, c3847b));
                T t9 = c19964f.f64587a;
                if (t9 != 0) {
                    return (C18218c) t9;
                }
                C19981l.m26531m("result");
                throw null;
        }
    }

    public /* synthetic */ C5812q(Object obj, int i10, Object obj2) {
        this.f19552a = i10;
        this.f19553b = obj;
        this.f19554c = obj2;
    }
}
