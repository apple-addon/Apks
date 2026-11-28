package p431Uc;

import java.io.File;
import java.io.IOException;
import p183Ic.C2364i;
import p183Ic.InterfaceC2366k;
import p225Kc.InterfaceC3281v;

/* JADX INFO: renamed from: Uc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6751a implements InterfaceC2366k<File, File> {
    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo3734a(File file, C2364i c2364i) throws IOException {
        return true;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<File> mo3735b(File file, int i10, int i11, C2364i c2364i) throws IOException {
        return new C6752b(file);
    }
}
