package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface r {
    default Z3.InterfaceC2806n[] a(android.net.Uri r1, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r2) {
            r0 = this;
            Z3.n[] r0 = r0.createExtractors()
            return r0
    }

    Z3.InterfaceC2806n[] createExtractors();
}
