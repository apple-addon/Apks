package ke;

import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: ke.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C19921b extends Exception {

    /* JADX INFO: renamed from: a */
    @Deprecated
    public final Status f64474a;

    public C19921b(Status status) {
        int i10 = status.f54261a;
        String str = status.f54262b;
        str = str == null ? "" : str;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 2 + String.valueOf(str).length());
        sb2.append(i10);
        sb2.append(": ");
        sb2.append(str);
        super(sb2.toString());
        this.f64474a = status;
    }
}
