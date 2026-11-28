package L4;

import J3.C1366x;
import android.text.SpannableStringBuilder;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        List<B3.a> list = (List) obj;
        list.sort(new f());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (B3.a aVar : list) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            spannableStringBuilder.append(aVar.f834a);
        }
        B3.a.C0012a c0012aA = ((B3.a) C1366x.b(1, list)).a();
        c0012aA.f851a = spannableStringBuilder;
        c0012aA.f852b = null;
        return c0012aA.a();
    }
}
