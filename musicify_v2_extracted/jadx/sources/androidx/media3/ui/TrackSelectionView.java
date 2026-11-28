package androidx.media3.ui;

import L4.h;
import L4.m;
import Uf.E;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p509z3.N;
import p509z3.O;
import p509z3.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LayoutInflater f32083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CheckedTextView f32084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckedTextView f32085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f32086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f32087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f32088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f32089h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f32090j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public m f32091k;
    public CheckedTextView[][] l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f32092x;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TrackSelectionView trackSelectionView = TrackSelectionView.this;
            HashMap map = trackSelectionView.f32088g;
            boolean z10 = true;
            if (view == trackSelectionView.f32084c) {
                trackSelectionView.f32092x = true;
                map.clear();
            } else if (view == trackSelectionView.f32085d) {
                trackSelectionView.f32092x = false;
                map.clear();
            } else {
                trackSelectionView.f32092x = false;
                Object tag = view.getTag();
                tag.getClass();
                b bVar = (b) tag;
                Q.a aVar = bVar.f32094a;
                N n10 = aVar.f86682b;
                O o10 = (O) map.get(n10);
                int i10 = bVar.f32095b;
                if (o10 == null) {
                    if (!trackSelectionView.f32090j && !map.isEmpty()) {
                        map.clear();
                    }
                    map.put(n10, new O(n10, E.E(Integer.valueOf(i10))));
                } else {
                    ArrayList arrayList = new ArrayList(o10.f86558b);
                    boolean zIsChecked = ((CheckedTextView) view).isChecked();
                    boolean z11 = trackSelectionView.f32089h && aVar.f86683c;
                    if (!z11 && (!trackSelectionView.f32090j || trackSelectionView.f32087f.size() <= 1)) {
                        z10 = false;
                    }
                    if (zIsChecked && z10) {
                        arrayList.remove(Integer.valueOf(i10));
                        if (arrayList.isEmpty()) {
                            map.remove(n10);
                        } else {
                            map.put(n10, new O(n10, arrayList));
                        }
                    } else if (!zIsChecked) {
                        if (z11) {
                            arrayList.add(Integer.valueOf(i10));
                            map.put(n10, new O(n10, arrayList));
                        } else {
                            map.put(n10, new O(n10, E.E(Integer.valueOf(i10))));
                        }
                    }
                }
            }
            trackSelectionView.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Q.a f32094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32095b;

        public b(Q.a aVar, int i10) {
            this.f32094a = aVar;
            this.f32095b = i10;
        }
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    public final void a() {
        this.f32084c.setChecked(this.f32092x);
        boolean z10 = this.f32092x;
        HashMap map = this.f32088g;
        this.f32085d.setChecked(!z10 && map.isEmpty());
        for (int i10 = 0; i10 < this.l.length; i10++) {
            O o10 = (O) map.get(((Q.a) this.f32087f.get(i10)).f86682b);
            int i11 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.l[i10];
                if (i11 < checkedTextViewArr.length) {
                    if (o10 != null) {
                        Object tag = checkedTextViewArr[i11].getTag();
                        tag.getClass();
                        this.l[i10][i11].setChecked(o10.f86558b.contains(Integer.valueOf(((b) tag).f32095b)));
                    } else {
                        checkedTextViewArr[i11].setChecked(false);
                    }
                    i11++;
                }
            }
        }
    }

    public final void b() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        ArrayList arrayList = this.f32087f;
        boolean zIsEmpty = arrayList.isEmpty();
        CheckedTextView checkedTextView = this.f32085d;
        CheckedTextView checkedTextView2 = this.f32084c;
        if (zIsEmpty) {
            checkedTextView2.setEnabled(false);
            checkedTextView.setEnabled(false);
            return;
        }
        checkedTextView2.setEnabled(true);
        checkedTextView.setEnabled(true);
        this.l = new CheckedTextView[arrayList.size()][];
        boolean z10 = this.f32090j && arrayList.size() > 1;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Q.a aVar = (Q.a) arrayList.get(i10);
            boolean z11 = this.f32089h && aVar.f86683c;
            CheckedTextView[][] checkedTextViewArr = this.l;
            int i11 = aVar.f86681a;
            checkedTextViewArr[i10] = new CheckedTextView[i11];
            b[] bVarArr = new b[i11];
            for (int i12 = 0; i12 < aVar.f86681a; i12++) {
                bVarArr[i12] = new b(aVar, i12);
            }
            for (int i13 = 0; i13 < i11; i13++) {
                LayoutInflater layoutInflater = this.f32083b;
                if (i13 == 0) {
                    addView(layoutInflater.inflate(R.layout.exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView3 = (CheckedTextView) layoutInflater.inflate((z11 || z10) ? android.R.layout.simple_list_item_multiple_choice : android.R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView3.setBackgroundResource(this.f32082a);
                m mVar = this.f32091k;
                b bVar = bVarArr[i13];
                checkedTextView3.setText(mVar.e(bVar.f32094a.f86682b.f86553d[bVar.f32095b]));
                checkedTextView3.setTag(bVarArr[i13]);
                if (aVar.f86684d[i13] != 4) {
                    checkedTextView3.setFocusable(false);
                    checkedTextView3.setEnabled(false);
                } else {
                    checkedTextView3.setFocusable(true);
                    checkedTextView3.setOnClickListener(this.f32086e);
                }
                this.l[i10][i13] = checkedTextView3;
                addView(checkedTextView3);
            }
        }
        a();
    }

    public boolean getIsDisabled() {
        return this.f32092x;
    }

    public Map<N, O> getOverrides() {
        return this.f32088g;
    }

    public void setAllowAdaptiveSelections(boolean z10) {
        if (this.f32089h != z10) {
            this.f32089h = z10;
            b();
        }
    }

    public void setAllowMultipleOverrides(boolean z10) {
        if (this.f32090j != z10) {
            this.f32090j = z10;
            if (!z10) {
                HashMap map = this.f32088g;
                if (map.size() > 1) {
                    ArrayList arrayList = this.f32087f;
                    HashMap map2 = new HashMap();
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        O o10 = (O) map.get(((Q.a) arrayList.get(i10)).f86682b);
                        if (o10 != null && map2.isEmpty()) {
                            map2.put(o10.f86557a, o10);
                        }
                    }
                    map.clear();
                    map.putAll(map2);
                }
            }
            b();
        }
    }

    public void setShowDisableOption(boolean z10) {
        this.f32084c.setVisibility(z10 ? 0 : 8);
    }

    public void setTrackNameProvider(m mVar) {
        mVar.getClass();
        this.f32091k = mVar;
        b();
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{android.R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f32082a = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f32083b = layoutInflaterFrom;
        a aVar = new a();
        this.f32086e = aVar;
        this.f32091k = new h(getResources());
        this.f32087f = new ArrayList();
        this.f32088g = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(android.R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f32084c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(R.string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(aVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(R.layout.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(android.R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f32085d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(R.string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(aVar);
        addView(checkedTextView2);
    }
}
