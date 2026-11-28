package p296O2;

import java.io.File;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: O2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4309d extends AbstractC19983n implements InterfaceC21222a<File> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21222a<File> f14604a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4309d(InterfaceC21222a<? extends File> interfaceC21222a) {
        super(0);
        this.f14604a = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final File invoke() {
        File fileInvoke = this.f14604a.invoke();
        C19981l.m26525g(fileInvoke, "<this>");
        String name = fileInvoke.getName();
        C19981l.m26524f(name, "getName(...)");
        if (C1708A.m2875f0('.', name, "").equals("preferences_pb")) {
            File absoluteFile = fileInvoke.getAbsoluteFile();
            C19981l.m26524f(absoluteFile, "file.absoluteFile");
            return absoluteFile;
        }
        throw new IllegalStateException(("File extension for file: " + fileInvoke + " does not match required extension for Preferences file: preferences_pb").toString());
    }
}
