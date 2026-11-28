package p631f2;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.C8837a;
import java.util.HashMap;
import java.util.HashSet;
import p612e2.AbstractC18230d;

/* JADX INFO: renamed from: f2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18361d {

    /* JADX INFO: renamed from: a */
    public int f59006a = -1;

    /* JADX INFO: renamed from: b */
    public int f59007b = -1;

    /* JADX INFO: renamed from: c */
    public String f59008c = null;

    /* JADX INFO: renamed from: d */
    public HashMap<String, C8837a> f59009d;

    /* JADX INFO: renamed from: a */
    public abstract void mo24464a(HashMap<String, AbstractC18230d> map);

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC18361d clone();

    /* JADX INFO: renamed from: c */
    public AbstractC18361d m24466c(AbstractC18361d abstractC18361d) {
        this.f59006a = abstractC18361d.f59006a;
        this.f59007b = abstractC18361d.f59007b;
        this.f59008c = abstractC18361d.f59008c;
        this.f59009d = abstractC18361d.f59009d;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo24467d(HashSet<String> hashSet);

    /* JADX INFO: renamed from: e */
    public abstract void mo24468e(Context context, AttributeSet attributeSet);

    /* JADX INFO: renamed from: f */
    public void mo24469f(HashMap<String, Integer> map) {
    }
}
