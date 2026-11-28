package ne;

import android.content.Intent;
import p750le.InterfaceC20364g;

/* JADX INFO: renamed from: ne.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20866w extends AbstractDialogInterfaceOnClickListenerC20867x {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f67708a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f67709b;

    public C20866w(Intent intent, InterfaceC20364g interfaceC20364g) {
        this.f67708a = intent;
        this.f67709b = interfaceC20364g;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, le.g] */
    @Override // ne.AbstractDialogInterfaceOnClickListenerC20867x
    /* JADX INFO: renamed from: a */
    public final void mo27436a() {
        Intent intent = this.f67708a;
        if (intent != null) {
            this.f67709b.startActivityForResult(intent, 2);
        }
    }
}
