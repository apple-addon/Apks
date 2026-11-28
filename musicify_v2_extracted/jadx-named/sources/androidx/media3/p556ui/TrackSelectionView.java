package androidx.media3.p556ui;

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
import p238L4.C3466h;
import p238L4.InterfaceC3471m;
import p434Uf.AbstractC6765E;
import p987z3.C25713N;
import p987z3.C25714O;
import p987z3.C25716Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final int f32563a;

    /* JADX INFO: renamed from: b */
    public final LayoutInflater f32564b;

    /* JADX INFO: renamed from: c */
    public final CheckedTextView f32565c;

    /* JADX INFO: renamed from: d */
    public final CheckedTextView f32566d;

    /* JADX INFO: renamed from: e */
    public final ViewOnClickListenerC9239a f32567e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f32568f;

    /* JADX INFO: renamed from: g */
    public final HashMap f32569g;

    /* JADX INFO: renamed from: h */
    public boolean f32570h;

    /* JADX INFO: renamed from: j */
    public boolean f32571j;

    /* JADX INFO: renamed from: k */
    public InterfaceC3471m f32572k;

    /* JADX INFO: renamed from: l */
    public CheckedTextView[][] f32573l;

    /* JADX INFO: renamed from: x */
    public boolean f32574x;

    /* JADX INFO: renamed from: androidx.media3.ui.TrackSelectionView$a */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC9239a implements View.OnClickListener {
        public ViewOnClickListenerC9239a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TrackSelectionView trackSelectionView = TrackSelectionView.this;
            HashMap map = trackSelectionView.f32569g;
            boolean z10 = true;
            if (view == trackSelectionView.f32565c) {
                trackSelectionView.f32574x = true;
                map.clear();
            } else if (view == trackSelectionView.f32566d) {
                trackSelectionView.f32574x = false;
                map.clear();
            } else {
                trackSelectionView.f32574x = false;
                Object tag = view.getTag();
                tag.getClass();
                C9240b c9240b = (C9240b) tag;
                C25716Q.a aVar = c9240b.f32576a;
                C25713N c25713n = aVar.f88608b;
                C25714O c25714o = (C25714O) map.get(c25713n);
                int i10 = c9240b.f32577b;
                if (c25714o == null) {
                    if (!trackSelectionView.f32571j && !map.isEmpty()) {
                        map.clear();
                    }
                    map.put(c25713n, new C25714O(c25713n, AbstractC6765E.m9119E(Integer.valueOf(i10))));
                } else {
                    ArrayList arrayList = new ArrayList(c25714o.f88480b);
                    boolean zIsChecked = ((CheckedTextView) view).isChecked();
                    boolean z11 = trackSelectionView.f32570h && aVar.f88609c;
                    if (!z11 && (!trackSelectionView.f32571j || trackSelectionView.f32568f.size() <= 1)) {
                        z10 = false;
                    }
                    if (zIsChecked && z10) {
                        arrayList.remove(Integer.valueOf(i10));
                        if (arrayList.isEmpty()) {
                            map.remove(c25713n);
                        } else {
                            map.put(c25713n, new C25714O(c25713n, arrayList));
                        }
                    } else if (!zIsChecked) {
                        if (z11) {
                            arrayList.add(Integer.valueOf(i10));
                            map.put(c25713n, new C25714O(c25713n, arrayList));
                        } else {
                            map.put(c25713n, new C25714O(c25713n, AbstractC6765E.m9119E(Integer.valueOf(i10))));
                        }
                    }
                }
            }
            trackSelectionView.m13043a();
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.TrackSelectionView$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C9240b {

        /* JADX INFO: renamed from: a */
        public final C25716Q.a f32576a;

        /* JADX INFO: renamed from: b */
        public final int f32577b;

        public C9240b(C25716Q.a aVar, int i10) {
            this.f32576a = aVar;
            this.f32577b = i10;
        }
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m13043a() {
        this.f32565c.setChecked(this.f32574x);
        boolean z10 = this.f32574x;
        HashMap map = this.f32569g;
        this.f32566d.setChecked(!z10 && map.isEmpty());
        for (int i10 = 0; i10 < this.f32573l.length; i10++) {
            C25714O c25714o = (C25714O) map.get(((C25716Q.a) this.f32568f.get(i10)).f88608b);
            int i11 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f32573l[i10];
                if (i11 < checkedTextViewArr.length) {
                    if (c25714o != null) {
                        Object tag = checkedTextViewArr[i11].getTag();
                        tag.getClass();
                        this.f32573l[i10][i11].setChecked(c25714o.f88480b.contains(Integer.valueOf(((C9240b) tag).f32577b)));
                    } else {
                        checkedTextViewArr[i11].setChecked(false);
                    }
                    i11++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13044b() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        ArrayList arrayList = this.f32568f;
        boolean zIsEmpty = arrayList.isEmpty();
        CheckedTextView checkedTextView = this.f32566d;
        CheckedTextView checkedTextView2 = this.f32565c;
        if (zIsEmpty) {
            checkedTextView2.setEnabled(false);
            checkedTextView.setEnabled(false);
            return;
        }
        checkedTextView2.setEnabled(true);
        checkedTextView.setEnabled(true);
        this.f32573l = new CheckedTextView[arrayList.size()][];
        boolean z10 = this.f32571j && arrayList.size() > 1;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            C25716Q.a aVar = (C25716Q.a) arrayList.get(i10);
            boolean z11 = this.f32570h && aVar.f88609c;
            CheckedTextView[][] checkedTextViewArr = this.f32573l;
            int i11 = aVar.f88607a;
            checkedTextViewArr[i10] = new CheckedTextView[i11];
            C9240b[] c9240bArr = new C9240b[i11];
            for (int i12 = 0; i12 < aVar.f88607a; i12++) {
                c9240bArr[i12] = new C9240b(aVar, i12);
            }
            for (int i13 = 0; i13 < i11; i13++) {
                LayoutInflater layoutInflater = this.f32564b;
                if (i13 == 0) {
                    addView(layoutInflater.inflate(R.layout.exo_list_divider, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView3 = (CheckedTextView) layoutInflater.inflate((z11 || z10) ? android.R.layout.simple_list_item_multiple_choice : android.R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView3.setBackgroundResource(this.f32563a);
                InterfaceC3471m interfaceC3471m = this.f32572k;
                C9240b c9240b = c9240bArr[i13];
                checkedTextView3.setText(interfaceC3471m.mo5392e(c9240b.f32576a.f88608b.f88475d[c9240b.f32577b]));
                checkedTextView3.setTag(c9240bArr[i13]);
                if (aVar.f88610d[i13] != 4) {
                    checkedTextView3.setFocusable(false);
                    checkedTextView3.setEnabled(false);
                } else {
                    checkedTextView3.setFocusable(true);
                    checkedTextView3.setOnClickListener(this.f32567e);
                }
                this.f32573l[i10][i13] = checkedTextView3;
                addView(checkedTextView3);
            }
        }
        m13043a();
    }

    public boolean getIsDisabled() {
        return this.f32574x;
    }

    public Map<C25713N, C25714O> getOverrides() {
        return this.f32569g;
    }

    public void setAllowAdaptiveSelections(boolean z10) {
        if (this.f32570h != z10) {
            this.f32570h = z10;
            m13044b();
        }
    }

    public void setAllowMultipleOverrides(boolean z10) {
        if (this.f32571j != z10) {
            this.f32571j = z10;
            if (!z10) {
                HashMap map = this.f32569g;
                if (map.size() > 1) {
                    ArrayList arrayList = this.f32568f;
                    HashMap map2 = new HashMap();
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        C25714O c25714o = (C25714O) map.get(((C25716Q.a) arrayList.get(i10)).f88608b);
                        if (c25714o != null && map2.isEmpty()) {
                            map2.put(c25714o.f88479a, c25714o);
                        }
                    }
                    map.clear();
                    map.putAll(map2);
                }
            }
            m13044b();
        }
    }

    public void setShowDisableOption(boolean z10) {
        this.f32565c.setVisibility(z10 ? 0 : 8);
    }

    public void setTrackNameProvider(InterfaceC3471m interfaceC3471m) {
        interfaceC3471m.getClass();
        this.f32572k = interfaceC3471m;
        m13044b();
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
        this.f32563a = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f32564b = layoutInflaterFrom;
        ViewOnClickListenerC9239a viewOnClickListenerC9239a = new ViewOnClickListenerC9239a();
        this.f32567e = viewOnClickListenerC9239a;
        this.f32572k = new C3466h(getResources());
        this.f32568f = new ArrayList();
        this.f32569g = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(android.R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f32565c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(R.string.exo_track_selection_none);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(viewOnClickListenerC9239a);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(R.layout.exo_list_divider, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(android.R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f32566d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(R.string.exo_track_selection_auto);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(viewOnClickListenerC9239a);
        addView(checkedTextView2);
    }
}
