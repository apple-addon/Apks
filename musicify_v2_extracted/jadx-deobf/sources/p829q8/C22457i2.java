package p829q8;

import android.text.SpannableStringBuilder;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.ConnectPost;
import java.util.regex.Matcher;
import p173I2.C2177e;
import p195J3.C2454F;
import p764m8.C20592a;
import p764m8.C20593b;
import p764m8.C20594c;

/* JADX INFO: renamed from: q8.i2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22457i2 extends AbstractC22329b0 {

    /* JADX INFO: renamed from: Z */
    public long f74288Z;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74288Z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 != i10) {
            return false;
        }
        ConnectPost connectPost = (ConnectPost) obj;
        m11695n0(0, connectPost);
        this.f73591Y = connectPost;
        synchronized (this) {
            this.f74288Z |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        long j13;
        String description;
        String str;
        long j14;
        String strM3865c;
        synchronized (this) {
            j10 = this.f74288Z;
            j11 = 0;
            this.f74288Z = 0L;
        }
        ConnectPost connectPost = (ConnectPost) this.f73591Y;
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
            int i11 = C22630s2.f75123b;
            Matcher matcher = C20594c.f66815a.matcher(str);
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
                        strM3865c = strArrSplit[2];
                        if (strM3865c != null && !strM3865c.isEmpty()) {
                            if (strM3865c.startsWith("\"") && strM3865c.endsWith("\"")) {
                                strM3865c = C2454F.m3865c(1, 1, strM3865c);
                            }
                        }
                    }
                    spannableStringBuilder2.append(str.subSequence(iEnd, matcher.start()));
                    int length = spannableStringBuilder2.length();
                    if (strM3865c == null && !strM3865c.isEmpty()) {
                        spannableStringBuilder2.append((CharSequence) strM3865c);
                        spannableStringBuilder2.setSpan(new C20592a(), length, strM3865c.length() + length, 17);
                        spannableStringBuilder2.setSpan(new C20593b(-16777216), length, strM3865c.length() + length, 17);
                    }
                    iEnd = matcher.end();
                    j11 = j12;
                    j15 = j14;
                }
                strM3865c = null;
                spannableStringBuilder2.append(str.subSequence(iEnd, matcher.start()));
                int length2 = spannableStringBuilder2.length();
                if (strM3865c == null) {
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
            C2177e.m3548a((CustomTextView) this.f73590X, spannableStringBuilder);
            ((CustomTextView) this.f73590X).setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74288Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74288Z = 2L;
        }
        m11684b0();
    }
}
