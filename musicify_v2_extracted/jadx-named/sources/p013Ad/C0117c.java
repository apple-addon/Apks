package p013Ad;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.model.Language;
import com.google.android.gms.internal.play_billing.C17485q2;
import com.google.android.gms.internal.play_billing.EnumC17490r2;
import java.util.ArrayList;
import p108F.C1195W;

/* JADX INFO: renamed from: Ad.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0117c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f391a;

    /* JADX INFO: renamed from: b */
    public Object f392b;

    /* JADX INFO: renamed from: c */
    public Object f393c;

    /* JADX INFO: renamed from: d */
    public Object f394d;

    public C0117c(EnumC17490r2 enumC17490r2, EnumC17490r2 enumC17490r3, C17485q2 c17485q2) {
        this.f391a = 3;
        this.f392b = enumC17490r2;
        this.f393c = enumC17490r3;
        this.f394d = c17485q2;
    }

    /* JADX INFO: renamed from: a */
    public String m256a(Language language) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(language.getCaption());
        sb2.append(" (");
        boolean zHasDolby = language.hasDolby();
        Context context = (Context) this.f394d;
        if (zHasDolby) {
            sb2.append(context.getString(R.string.show_hasDolby));
            sb2.append(", ");
        }
        if (language.hasStereo()) {
            sb2.append(context.getString(R.string.show_hasStereo));
            sb2.append(", ");
        }
        if (language.hasClosedCaptioning()) {
            sb2.append(context.getString(R.string.show_cc));
            sb2.append(", ");
        }
        if (language.hasSDH()) {
            sb2.append(context.getString(R.string.show_hasSDH));
            sb2.append(", ");
        }
        if (language.hasSubtitles()) {
            sb2.append(context.getString(R.string.show_hasSubtitles));
            sb2.append(", ");
        }
        int length = sb2.length() - 1;
        int length2 = sb2.length() - 2;
        if (sb2.charAt(length) == '(') {
            sb2.deleteCharAt(length);
        }
        if (sb2.charAt(length2) == ',') {
            sb2.deleteCharAt(length2);
            sb2.deleteCharAt(length2);
            sb2.append(")");
        }
        return sb2.toString();
    }

    public String toString() {
        switch (this.f391a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("[ClassStack (self-refs: ");
                ArrayList arrayList = (ArrayList) this.f394d;
                sb2.append(arrayList == null ? "0" : String.valueOf(arrayList.size()));
                sb2.append(')');
                while (this != null) {
                    sb2.append(' ');
                    sb2.append(((Class) this.f393c).getName());
                    this = (C0117c) this.f392b;
                }
                sb2.append(']');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public C0117c(C0117c c0117c, Class cls) {
        this.f391a = 0;
        this.f392b = c0117c;
        this.f393c = cls;
    }

    public C0117c(int i10) {
        this.f391a = i10;
        switch (i10) {
            case 2:
                break;
            default:
                this.f392b = C1195W.m2076b();
                break;
        }
    }
}
