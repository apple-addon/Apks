package p389Sb;

import kotlin.jvm.internal.C19981l;
import p881t8.C23301b;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;

/* JADX INFO: renamed from: Sb.l5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6093l5 implements InterfaceC23302c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6072i5 f20569a;

    public C6093l5(C6072i5 c6072i5) {
        this.f20569a = c6072i5;
    }

    @Override // p881t8.InterfaceC23302c
    public final String getIdForDownloadProgress() {
        return String.valueOf(this.f20569a.f20482h);
    }

    @Override // p881t8.InterfaceC23302c
    public final void onDownloadProgressChanged(float f10) {
        C6072i5 c6072i5 = this.f20569a;
        C6072i5.m8412c(c6072i5, new C6079j5(c6072i5, f10, 0));
    }

    @Override // p881t8.InterfaceC23302c
    public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d newState) {
        C19981l.m26525g(newState, "newState");
        if (newState == EnumC23303d.SERVICE_DOWNLOAD_NUMBER_UPDATE) {
            return;
        }
        C6072i5 c6072i5 = this.f20569a;
        C6072i5.m8412c(c6072i5, new C6086k5(c6072i5, c23301b, newState, 0));
    }

    @Override // p881t8.InterfaceC23302c
    public final boolean shouldReceiveDownloadProgress() {
        return this.f20569a.f20482h > 0;
    }
}
