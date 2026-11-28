package O2;

import Gj.A;
import java.io.File;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends n implements p308oi.a<File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<File> f14421a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d(p308oi.a<? extends File> aVar) {
        super(0);
        this.f14421a = aVar;
    }

    @Override // p308oi.a
    public final File invoke() {
        File fileInvoke = this.f14421a.invoke();
        l.g(fileInvoke, "<this>");
        String name = fileInvoke.getName();
        l.f(name, "getName(...)");
        if (A.f0('.', name, "").equals("preferences_pb")) {
            File absoluteFile = fileInvoke.getAbsoluteFile();
            l.f(absoluteFile, "file.absoluteFile");
            return absoluteFile;
        }
        throw new IllegalStateException(("File extension for file: " + fileInvoke + " does not match required extension for Preferences file: preferences_pb").toString());
    }
}
