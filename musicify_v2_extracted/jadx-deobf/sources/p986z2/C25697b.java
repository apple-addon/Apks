package p986z2;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: renamed from: z2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25697b extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25698c f88349a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25697b(InputConnection inputConnection, InterfaceC25698c interfaceC25698c) {
        super(inputConnection, false);
        this.f88349a = interfaceC25698c;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        if (this.f88349a.mo834a(inputContentInfo == null ? null : new C25699d(new C25699d.a(inputContentInfo)), i10, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i10, bundle);
    }
}
