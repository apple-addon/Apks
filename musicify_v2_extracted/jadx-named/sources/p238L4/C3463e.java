package p238L4;

import android.text.SpannableStringBuilder;
import java.util.List;
import java.util.function.Function;
import p025B3.C0229a;
import p195J3.C2533x;

/* JADX INFO: renamed from: L4.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3463e implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        List<C0229a> list = (List) obj;
        list.sort(new C3464f());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (C0229a c0229a : list) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            spannableStringBuilder.append(c0229a.f813a);
        }
        C0229a.a aVarM475a = ((C0229a) C2533x.m4042b(1, list)).m475a();
        aVarM475a.f831a = spannableStringBuilder;
        aVarM475a.f832b = null;
        return aVarM475a.m477a();
    }
}
