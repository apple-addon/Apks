package p338q8;

import I2.e;
import J3.F;
import android.text.SpannableStringBuilder;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.ConnectPost;
import java.util.regex.Matcher;
import p259m8.a;
import p259m8.b;
import p259m8.c;

/* JADX INFO: renamed from: q8.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5937i2 extends AbstractC5816b0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f72580Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72580Z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        ConnectPost connectPost = (ConnectPost) obj;
        n0(0, connectPost);
        this.f71883Y = connectPost;
        synchronized (this) {
            this.f72580Z |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        long j12;
        long j13;
        String description;
        String str;
        long j14;
        String strC;
        synchronized (this) {
            j10 = this.f72580Z;
            j11 = 0;
            this.f72580Z = 0L;
        }
        ConnectPost connectPost = (ConnectPost) this.f71883Y;
        long j15 = 3;
        long j16 = j10 & 3;
        int i10 = 0;
        SpannableStringBuilder spannableStringBuilder = null;
        if (j16 != 0) {
            if (connectPost != null) {
                str = connectPost.message;
                description = connectPost.getDescription();
            } else {
                description = null;
                str = null;
            }
            int i11 = C6105s2.f73415b;
            Matcher matcher = c.f65163a.matcher(str);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            int iEnd = 0;
            while (true) {
                j12 = j11;
                if (!matcher.find()) {
                    break;
                }
                String strGroup = matcher.group(1);
                if (strGroup == null || strGroup.isEmpty()) {
                    j14 = j15;
                } else {
                    j14 = j15;
                    String[] strArrSplit = strGroup.split(":", 3);
                    if (strArrSplit.length == 3) {
                        String str2 = strArrSplit[0];
                        String str3 = strArrSplit[1];
                        strC = strArrSplit[2];
                        if (strC != null && !strC.isEmpty()) {
                            if (strC.startsWith("\"") && strC.endsWith("\"")) {
                                strC = F.c(1, 1, strC);
                            }
                        }
                    }
                    spannableStringBuilder2.append(str.subSequence(iEnd, matcher.start()));
                    int length = spannableStringBuilder2.length();
                    if (strC == null && !strC.isEmpty()) {
                        spannableStringBuilder2.append((CharSequence) strC);
                        spannableStringBuilder2.setSpan(new a(), length, strC.length() + length, 17);
                        spannableStringBuilder2.setSpan(new b(-16777216), length, strC.length() + length, 17);
                    }
                    iEnd = matcher.end();
                    j11 = j12;
                    j15 = j14;
                }
                strC = null;
                spannableStringBuilder2.append(str.subSequence(iEnd, matcher.start()));
                int length2 = spannableStringBuilder2.length();
                if (strC == null) {
                }
                iEnd = matcher.end();
                j11 = j12;
                j15 = j14;
            }
            j13 = j15;
            spannableStringBuilder2.append(str.subSequence(iEnd, str.length()));
            boolean z10 = description != null;
            if (j16 != 0) {
                j10 |= z10 ? 8L : 4L;
            }
            i10 = z10 ? 0 : 8;
            spannableStringBuilder = spannableStringBuilder2;
        } else {
            j12 = 0;
            j13 = 3;
        }
        if ((j10 & j13) != j12) {
            e.a((CustomTextView) this.f71882X, spannableStringBuilder);
            ((CustomTextView) this.f71882X).setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72580Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72580Z = 2L;
        }
        b0();
    }
}
