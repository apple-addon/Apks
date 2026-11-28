package Ad;

import F.W;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.model.Language;
import com.google.android.gms.internal.play_billing.C4807q2;
import com.google.android.gms.internal.play_billing.EnumC4810r2;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f429d;

    public c(EnumC4810r2 enumC4810r2, EnumC4810r2 enumC4810r3, C4807q2 c4807q2) {
        this.f426a = 3;
        this.f427b = enumC4810r2;
        this.f428c = enumC4810r3;
        this.f429d = c4807q2;
    }

    public String a(Language language) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(language.getCaption());
        sb2.append(" (");
        boolean zHasDolby = language.hasDolby();
        Context context = (Context) this.f429d;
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
        switch (this.f426a) {
            case 0:
                StringBuilder sb2 = new StringBuilder("[ClassStack (self-refs: ");
                ArrayList arrayList = (ArrayList) this.f429d;
                sb2.append(arrayList == null ? "0" : String.valueOf(arrayList.size()));
                sb2.append(')');
                while (this != null) {
                    sb2.append(' ');
                    sb2.append(((Class) this.f428c).getName());
                    this = (c) this.f427b;
                }
                sb2.append(']');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public c(c cVar, Class cls) {
        this.f426a = 0;
        this.f427b = cVar;
        this.f428c = cls;
    }

    public c(int i10) {
        this.f426a = i10;
        switch (i10) {
            case 2:
                break;
            default:
                this.f427b = W.b();
                break;
        }
    }
}
