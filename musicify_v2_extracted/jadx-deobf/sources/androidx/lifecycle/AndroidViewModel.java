package androidx.lifecycle;

import android.app.Application;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0006*\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, m26487d2 = {"Landroidx/lifecycle/AndroidViewModel;", "Landroidx/lifecycle/b0;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "T", "getApplication", "()Landroid/app/Application;", "Landroid/app/Application;", "lifecycle-viewmodel"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public class AndroidViewModel extends AbstractC9159b0 {
    private final Application application;

    public AndroidViewModel(Application application) {
        C19981l.m26525g(application, "application");
        this.application = application;
    }

    public <T extends Application> T getApplication() {
        T t9 = (T) this.application;
        C19981l.m26523e(t9, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
        return t9;
    }
}
