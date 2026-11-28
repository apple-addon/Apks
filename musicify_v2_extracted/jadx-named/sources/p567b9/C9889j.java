package p567b9;

import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b9.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9889j implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36078a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f36079b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f36080c;

    public /* synthetic */ C9889j(ChildAccountCreationEmailFragment childAccountCreationEmailFragment, InterfaceC25623t0 interfaceC25623t0) {
        this.f36080c = childAccountCreationEmailFragment;
        this.f36079b = interfaceC25623t0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        boolean z10;
        Object obj = this.f36080c;
        InterfaceC25623t0 interfaceC25623t0 = this.f36079b;
        switch (this.f36078a) {
            case 0:
                int i10 = ChildAccountCreationEmailFragment.f44539f;
                ((ChildAccountCreationEmailFragment) obj).m16373z1((String) interfaceC25623t0.getValue());
                return Unit.f64582a;
            default:
                if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                    z10 = false;
                } else {
                    InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) obj;
                    if (((EnumC11156j) interfaceC25623t1.getValue()) == EnumC11156j.GENERATING || ((EnumC11156j) interfaceC25623t1.getValue()) == EnumC11156j.GENERATED_TRACKS_LOADED || ((EnumC11156j) interfaceC25623t1.getValue()) == EnumC11156j.REFINING) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                return Boolean.valueOf(z10);
        }
    }

    public /* synthetic */ C9889j(InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1) {
        this.f36079b = interfaceC25623t0;
        this.f36080c = interfaceC25623t1;
    }
}
