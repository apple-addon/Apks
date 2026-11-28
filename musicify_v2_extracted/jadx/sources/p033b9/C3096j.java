package p033b9;

import com.apple.android.music.collection.mediaapi.viewmodel.j;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment;
import kotlin.Unit;
import p308oi.a;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: b9.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3096j implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35531a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f35532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35533c;

    public /* synthetic */ C3096j(ChildAccountCreationEmailFragment childAccountCreationEmailFragment, InterfaceC7000t0 interfaceC7000t0) {
        this.f35533c = childAccountCreationEmailFragment;
        this.f35532b = interfaceC7000t0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        boolean z10;
        Object obj = this.f35533c;
        InterfaceC7000t0 interfaceC7000t0 = this.f35532b;
        switch (this.f35531a) {
            case 0:
                int i10 = ChildAccountCreationEmailFragment.f43321f;
                ((ChildAccountCreationEmailFragment) obj).z1((String) interfaceC7000t0.getValue());
                return Unit.f62964a;
            default:
                if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                    z10 = false;
                } else {
                    InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) obj;
                    if (((j) interfaceC7000t1.getValue()) == j.GENERATING || ((j) interfaceC7000t1.getValue()) == j.GENERATED_TRACKS_LOADED || ((j) interfaceC7000t1.getValue()) == j.REFINING) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                return Boolean.valueOf(z10);
        }
    }

    public /* synthetic */ C3096j(InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1) {
        this.f35532b = interfaceC7000t0;
        this.f35533c = interfaceC7000t1;
    }
}
