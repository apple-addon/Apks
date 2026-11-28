package p238L4;

import java.util.Arrays;
import java.util.function.Function;
import p025B3.C0229a;

/* JADX INFO: renamed from: L4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3462d implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        C0229a c0229a = (C0229a) obj;
        return Integer.valueOf(Arrays.hashCode(new Object[]{c0229a.f814b, c0229a.f815c, Integer.valueOf(c0229a.f818f), Integer.valueOf(c0229a.f819g), Integer.valueOf(c0229a.f821i), Integer.valueOf(c0229a.f825m), Float.valueOf(c0229a.f827o), Integer.valueOf(c0229a.f828p), Float.valueOf(c0229a.f829q)}));
    }
}
