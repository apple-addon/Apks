package com.apple.android.music.metrics;

import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.C10392J;
import com.apple.android.music.C10604Y0;
import com.apple.android.music.R;
import com.apple.android.music.common.SnappyGridLayoutManager;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import java.util.ArrayList;
import java.util.Iterator;
import p108F.C1199a;
import p119Fa.C1377e;
import p119Fa.C1379g;
import p119Fa.C1384l;
import p119Fa.C1386n;
import p282N8.C3931c;
import p282N8.C3932d;
import p524Z6.C8237d;
import p579c8.C10150a;

/* JADX INFO: renamed from: com.apple.android.music.metrics.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13333d extends C3932d {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p282N8.C3932d
    /* JADX INFO: renamed from: c */
    public final ArrayList mo6030c() {
        int iM13400f1;
        int iM13398e1;
        MediaEntity mediaEntity;
        Object tag;
        C3931c c3931c;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f13423c;
        C1199a c1199a = this.f13421a;
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                C3931c c3931c2 = (C3931c) c1199a.get((String) it.next());
                if (c3931c2 != null) {
                    arrayList2.add(c3931c2);
                }
            }
        } else {
            for (RecyclerView recyclerView : this.f13422b) {
                RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
                if (layoutManager instanceof SnappyGridLayoutManager) {
                    SnappyGridLayoutManager snappyGridLayoutManager = (SnappyGridLayoutManager) layoutManager;
                    iM13398e1 = snappyGridLayoutManager.f41842Q;
                    iM13400f1 = iM13398e1 == 0 ? 0 : Math.min(iM13398e1 + 1, snappyGridLayoutManager.m13588T() - 1);
                } else if (layoutManager instanceof LinearLayoutManager) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    iM13398e1 = linearLayoutManager.m13398e1();
                    iM13400f1 = linearLayoutManager.m13400f1();
                } else {
                    iM13400f1 = -1;
                    iM13398e1 = -1;
                }
                if (iM13398e1 != -1 && iM13400f1 != -1) {
                    while (iM13398e1 <= iM13400f1) {
                        RecyclerView.AbstractC9399D abstractC9399DM13450J = recyclerView.m13450J(iM13398e1);
                        if (abstractC9399DM13450J instanceof C8237d.b) {
                            Iterator it2 = ((C8237d.b) abstractC9399DM13450J).f28621v.iterator();
                            while (it2.hasNext()) {
                                C3931c c3931c3 = (C3931c) c1199a.get((String) it2.next());
                                if (c3931c3 != null) {
                                    arrayList2.add(c3931c3);
                                }
                            }
                        }
                        if (abstractC9399DM13450J instanceof C10392J) {
                            C10392J c10392j = (C10392J) abstractC9399DM13450J;
                            c10392j.m14895s();
                            String string = null;
                            arrayList = null;
                            ArrayList arrayList4 = null;
                            string = null;
                            string = null;
                            if (c10392j.f37987u instanceof C1384l) {
                                c10392j.m14895s();
                                mediaEntity = ((C1384l) c10392j.f37987u).f4208x;
                            } else {
                                mediaEntity = null;
                            }
                            c10392j.m14895s();
                            if (c10392j.f37987u instanceof C1379g) {
                                c10392j.m14895s();
                                mediaEntity = ((C1379g) c10392j.f37987u).f4188x;
                            }
                            c10392j.m14895s();
                            if (c10392j.f37987u instanceof C1386n) {
                                c10392j.m14895s();
                                mediaEntity = ((C1386n) c10392j.f37987u).f4218x;
                            }
                            c10392j.m14895s();
                            if (c10392j.f37987u instanceof C1377e) {
                                c10392j.m14895s();
                                mediaEntity = ((C1377e) c10392j.f37987u).f4176k;
                            }
                            c10392j.m14895s();
                            if (c10392j.f37987u instanceof C10604Y0) {
                                c10392j.m14895s();
                                C10604Y0 c10604y0 = (C10604Y0) c10392j.f37987u;
                                if (c10604y0 != null && (arrayList = c10604y0.f39422y) != null) {
                                    arrayList4 = new ArrayList();
                                    Iterator it3 = arrayList.iterator();
                                    while (it3.hasNext()) {
                                        C3931c c3931cM6032e = m6032e((String) it3.next());
                                        if (c3931cM6032e != null) {
                                            arrayList4.add(c3931cM6032e);
                                        }
                                    }
                                }
                                if (arrayList4 != null) {
                                    arrayList2.addAll(arrayList4);
                                }
                            } else {
                                if (mediaEntity != null) {
                                    string = mediaEntity instanceof Search2Hint ? ((Search2Hint) mediaEntity).getDisplayTerm() : mediaEntity.getId();
                                } else {
                                    c10392j.m14895s();
                                    if (c10392j.f37989w instanceof AbstractC10432l.a) {
                                        c10392j.m14895s();
                                        ViewDataBinding viewDataBinding = ((AbstractC10432l.a) c10392j.f37989w).f38088a;
                                        if (viewDataBinding != null && (tag = viewDataBinding.f31017d.getTag(R.id.media_entity_id)) != null) {
                                            string = tag.toString();
                                        }
                                    } else {
                                        c10392j.m14895s();
                                        if (c10392j.f37987u instanceof C10150a) {
                                            c10392j.m14895s();
                                            string = ((C10150a) c10392j.f37987u).f37176H;
                                        }
                                    }
                                }
                                if (string != null && (c3931c = (C3931c) c1199a.get(string)) != null) {
                                    if (c3931c.f13399u) {
                                        c3931c.f13379a = "libraryItem";
                                    }
                                    arrayList2.add(c3931c);
                                }
                            }
                        }
                        iM13398e1++;
                    }
                }
            }
        }
        return arrayList2;
    }
}
