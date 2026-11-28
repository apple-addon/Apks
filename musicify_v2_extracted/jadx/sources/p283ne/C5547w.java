package p283ne;

import android.content.Intent;
import p245le.InterfaceC5402g;

/* JADX INFO: renamed from: ne.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5547w extends AbstractDialogInterfaceOnClickListenerC5548x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f66050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f66051b;

    public C5547w(Intent intent, InterfaceC5402g interfaceC5402g) {
        this.f66050a = intent;
        this.f66051b = interfaceC5402g;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, le.g] */
    @Override // p283ne.AbstractDialogInterfaceOnClickListenerC5548x
    public final void a() {
        Intent intent = this.f66050a;
        if (intent != null) {
            this.f66051b.startActivityForResult(intent, 2);
        }
    }
}
