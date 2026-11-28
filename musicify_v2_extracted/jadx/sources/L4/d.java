package L4;

import java.util.Arrays;
import java.util.function.Function;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        B3.a aVar = (B3.a) obj;
        return Integer.valueOf(Arrays.hashCode(new Object[]{aVar.f835b, aVar.f836c, Integer.valueOf(aVar.f839f), Integer.valueOf(aVar.f840g), Integer.valueOf(aVar.f842i), Integer.valueOf(aVar.f845m), Float.valueOf(aVar.f847o), Integer.valueOf(aVar.f848p), Float.valueOf(aVar.f849q)}));
    }
}
