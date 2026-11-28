package Ud;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface a {
    void b(View view, int i10, int i11, c cVar);

    int c(int i10, int i11, int i12);

    View d(int i10);

    int e(int i10, int i11, int i12);

    void g(View view, int i10);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<c> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    int h(View view);

    void i(c cVar);

    View j(int i10);

    int k(View view, int i10, int i11);

    boolean l();

    void setFlexLines(List<c> list);
}
